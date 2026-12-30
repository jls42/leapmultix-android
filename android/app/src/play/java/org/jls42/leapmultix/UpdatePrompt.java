package org.jls42.leapmultix;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;

/**
 * Mise à jour au lancement, par l'écran de Google Play (« in-app updates », mise à jour immédiate).
 *
 * L'appli demande au Play Store installé sur le téléphone si une version plus récente existe ;
 * s'il y en a une, Google Play affiche son propre écran, dans la langue du téléphone : accepté,
 * il montre l'avancement du téléchargement par-dessus le jeu, installe la nouvelle version puis
 * relance l'appli tout seul. Le joueur voit donc ce qui se passe, du début à la fin.
 *
 * Refusé, ou en échec, le jeu s'ouvre normalement, et la même version n'est reproposée qu'après
 * ASK_AGAIN_MS. Une mise à jour acceptée puis interrompue (appli quittée pendant l'écran de
 * Google Play) reprend quand l'appli revient au premier plan (resumeIfStalled, dans onResume).
 *
 * Tout échec du Play Store reste muet et le jeu démarre comme avant : appli installée hors du
 * Play Store (appli d'essai), Play Store absent, pas de réseau.
 */
final class UpdatePrompt {

    static final long ASK_AGAIN_MS = TimeUnit.DAYS.toMillis(3);
    private static final String PREFS = "mise_a_jour";
    private static final String DECLINED_VERSION = "version_refusee";
    private static final String DECLINED_AT = "refusee_le";

    /** Version refusée (ou en échec) et quand : de quoi ne pas la reproposer à chaque lancement */
    interface Declines {
        int version();

        long at();

        void remember(int version, long at);
    }

    private final AppUpdateManager manager;
    private final ActivityResultLauncher<IntentSenderRequest> launcher;
    private final Declines declines;
    private final BooleanSupplier gone;
    private final LongSupplier clock;
    private final Executor executor;
    private int offeredVersion;

    /** À créer dans onCreate : l'activité n'accepte plus de nouveau lanceur une fois démarrée */
    UpdatePrompt(ComponentActivity activity) {
        this.manager = AppUpdateManagerFactory.create(activity);
        this.declines = new StoredDeclines(activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE));
        // La réponse de Google Play peut arriver après la fermeture de l'appli
        this.gone = () -> activity.isFinishing() || activity.isDestroyed();
        this.clock = System::currentTimeMillis;
        // Les réponses de Google Play sont traitées sur le fil de l'écran, qui ouvre la fenêtre
        this.executor = ContextCompat.getMainExecutor(activity);
        this.launcher = activity.registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), result ->
            onAnswer(result.getResultCode())
        );
    }

    /** Pour les tests : un gestionnaire de Google Play factice, sans activité */
    UpdatePrompt(
        AppUpdateManager manager,
        ActivityResultLauncher<IntentSenderRequest> launcher,
        Declines declines,
        BooleanSupplier gone,
        LongSupplier clock,
        Executor executor
    ) {
        this.manager = manager;
        this.launcher = launcher;
        this.declines = declines;
        this.gone = gone;
        this.clock = clock;
        this.executor = executor;
    }

    /** Au lancement, une fois le jeu affiché : propose la version plus récente s'il en existe une */
    void checkAtLaunch() {
        ask(this::onInfo);
    }

    /** Au retour au premier plan : une mise à jour acceptée puis interrompue reprend */
    void resumeIfStalled() {
        ask(info -> {
            if (!gone.getAsBoolean() && stalled(info.updateAvailability())) start(info);
        });
    }

    private void ask(OnSuccessListener<AppUpdateInfo> then) {
        manager
            .getAppUpdateInfo()
            .addOnSuccessListener(executor, then)
            .addOnFailureListener(executor, error -> {
                // Pas de Play Store, appli d'essai, pas de réseau : le jeu continue sans invite
            });
    }

    private void onInfo(AppUpdateInfo info) {
        // Une mise à jour interrompue reprend déjà dans onResume (resumeIfStalled) : pas deux fois
        if (!gone.getAsBoolean() && canOffer(info)) start(info);
    }

    private void start(AppUpdateInfo info) {
        offeredVersion = info.availableVersionCode();
        try {
            manager.startUpdateFlowForResult(info, launcher, immediate());
        } catch (IllegalStateException | ActivityNotFoundException error) {
            // L'écran de Google Play ne peut pas s'ouvrir : pas de mise à jour cette fois
        }
    }

    private static AppUpdateOptions immediate() {
        return AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build();
    }

    /** Une version à proposer : il en existe une, pas déjà en route, et pas refusée il y a peu */
    private boolean canOffer(AppUpdateInfo info) {
        // Le Play Store l'installe déjà de lui-même : pas d'écran par-dessus
        if (inProgress(info.installStatus())) return false;
        if (info.updateAvailability() != UpdateAvailability.UPDATE_AVAILABLE) return false;
        if (!info.isUpdateTypeAllowed(immediate())) return false;
        return !declinedRecently(declines.version(), declines.at(), info.availableVersionCode(), clock.getAsLong());
    }

    /** Mise à jour acceptée dans l'appli, interrompue avant la fin : Google la dit « en cours » */
    static boolean stalled(int updateAvailability) {
        return updateAvailability == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS;
    }

    /** Téléchargement ou installation déjà en cours */
    static boolean inProgress(int installStatus) {
        return (
            installStatus == InstallStatus.PENDING ||
            installStatus == InstallStatus.DOWNLOADING ||
            installStatus == InstallStatus.INSTALLING
        );
    }

    /**
     * Réponse de l'écran de Google Play. Acceptée, la mise à jour suit son cours (l'appli est
     * relancée à la fin) ; refusée ou en échec, la version n'est reproposée qu'après ASK_AGAIN_MS.
     */
    void onAnswer(int resultCode) {
        if (resultCode == Activity.RESULT_OK || offeredVersion == 0) return;
        declines.remember(offeredVersion, clock.getAsLong());
    }

    /**
     * La version proposée vient-elle d'être refusée ? Une version plus récente se propose tout de
     * suite ; une horloge reculée ne bloque pas l'invite.
     */
    static boolean declinedRecently(int declinedVersion, long declinedAt, int availableVersion, long now) {
        if (declinedVersion != availableVersion) return false;
        long since = now - declinedAt;
        return since >= 0 && since < ASK_AGAIN_MS;
    }

    /** Refus gardés dans les préférences de l'appli, comme avant */
    private static final class StoredDeclines implements Declines {

        private final SharedPreferences prefs;

        StoredDeclines(SharedPreferences prefs) {
            this.prefs = prefs;
        }

        @Override
        public int version() {
            return prefs.getInt(DECLINED_VERSION, 0);
        }

        @Override
        public long at() {
            return prefs.getLong(DECLINED_AT, 0);
        }

        @Override
        public void remember(int version, long at) {
            prefs.edit().putInt(DECLINED_VERSION, version).putLong(DECLINED_AT, at).apply();
        }
    }
}
