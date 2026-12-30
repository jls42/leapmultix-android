package org.jls42.leapmultix;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Demande à Google Play la voix d'une langue que le téléphone n'a pas reçue. Google Play ne
 * livre à l'installation que les ressources des langues du téléphone ; un joueur qui met le
 * jeu dans une autre langue (ou dont le téléphone n'est ni en français, ni en anglais, ni en
 * espagnol) obtient sa voix par ce téléchargement, une fois, quand il l'accepte dans le jeu.
 *
 * Une seule demande à Google Play à la fois (DownloadQueue). Quand Google Play refuse en disant
 * que l'appli ne lui appartient pas, la voix est demandée par la langue de l'appli
 * (AppLanguageRoute). Chaque changement (téléchargement, arrivée, échec) est dit à l'écouteur,
 * qui le transmet au jeu (VoicePlugin).
 */
final class VoiceLanguages implements VoiceDownloads {

    static final int CONFIRM_REQUEST = 4207;
    private static final String TAG = "LeapMultixVoix";

    private final SplitInstallManager manager;
    private final Map<String, Integer> pending = new HashMap<>();
    /** Une seule demande à Google Play à la fois : les autres attendent leur tour */
    private final DownloadQueue queue = new DownloadQueue();
    private final AppLanguageRoute route;
    private final Handler main = new Handler(Looper.getMainLooper());
    private Listener listener = (lang, state, percent, errorCode) -> {};
    private WeakReference<Activity> activity = new WeakReference<>(null);

    VoiceLanguages(Context app) {
        this.manager = SplitInstallManagerFactory.create(app);
        this.route = new AppLanguageRoute(app);
        manager.registerListener(this::onState);
    }

    @Override
    public void listen(Listener changes) {
        listener = changes;
    }

    @Override
    public void attach(Activity screen) {
        activity = new WeakReference<>(screen);
    }

    @Override
    public synchronized int percentOf(String lang) {
        Integer percent = pending.get(lang);
        return percent == null ? -1 : percent;
    }

    /** Faut-il lancer une demande ? Jamais pour une langue déjà là ou déjà demandée */
    static boolean shouldRequest(boolean installed, boolean pending) {
        return !installed && !pending;
    }

    /** Part téléchargée, de 0 à 100 ; 0 tant que la taille n'est pas connue */
    static int percent(long downloaded, long total) {
        if (total <= 0 || downloaded <= 0) return 0;
        return (int) Math.min(100, downloaded * 100 / total);
    }

    @Override
    public boolean download(String lang, boolean installed) {
        boolean now;
        synchronized (this) {
            if (!shouldRequest(installed, pending.containsKey(lang))) return false;
            pending.put(lang, 0);
            now = queue.request(lang);
        }
        if (now) main.post(() -> start(lang));
        // Une autre voix se télécharge : celle-ci attend son tour, le jeu le dit déjà
        else listener.onChange(lang, DOWNLOADING, 0, 0);
        return true;
    }

    /** La demande en cours est finie (arrivée ou échec) : la suivante part */
    private void startNext(String finished) {
        String next = queue.finish(finished);
        if (next != null) main.post(() -> start(next));
    }

    private void start(String lang) {
        SplitInstallRequest request = SplitInstallRequest.newBuilder().addLanguage(Locale.forLanguageTag(lang)).build();
        Log.i(TAG, "voix demandée à Google Play : " + lang);
        listener.onChange(lang, DOWNLOADING, 0, 0);
        manager
            .startInstall(request)
            .addOnFailureListener(error -> {
                int code = error instanceof SplitInstallException ? ((SplitInstallException) error).getErrorCode() : -100;
                if (route.takes(code)) viaAppLanguage(lang);
                else failed(lang, code);
            });
    }

    /** Google Play refuse de reconnaître l'appli : la voix passe par la langue de l'appli */
    private void viaAppLanguage(String lang) {
        Log.w(TAG, "Google Play refuse la demande (" + lang + ") : passage par la langue de l'appli");
        route.request(lang, (arrived, landed) -> {
            if (landed) installed(arrived);
            else failed(arrived, AppLanguageRoute.NOT_OWNED);
        });
    }

    private void failed(String lang, int errorCode) {
        Log.w(TAG, "voix non obtenue (" + lang + ") : erreur " + errorCode);
        synchronized (this) {
            if (pending.remove(lang) == null) return;
        }
        listener.onChange(lang, FAILED, 0, errorCode);
        startNext(lang);
    }

    private void onState(SplitInstallSessionState state) {
        switch (state.status()) {
            case SplitInstallSessionStatus.DOWNLOADING:
                progressAll(state);
                break;
            case SplitInstallSessionStatus.INSTALLED:
                installedAll(state);
                break;
            case SplitInstallSessionStatus.FAILED:
            case SplitInstallSessionStatus.CANCELED:
                failedAll(state);
                break;
            case SplitInstallSessionStatus.REQUIRES_USER_CONFIRMATION:
                confirm(state);
                break;
            default:
                // En attente ou en cours d'installation : rien à dire de plus
                break;
        }
    }

    private void progressAll(SplitInstallSessionState state) {
        int done = percent(state.bytesDownloaded(), state.totalBytesToDownload());
        for (String lang : state.languages()) progress(lang, done);
    }

    private void installedAll(SplitInstallSessionState state) {
        for (String lang : state.languages()) installed(lang);
    }

    private void failedAll(SplitInstallSessionState state) {
        for (String lang : state.languages()) failed(lang, state.errorCode());
    }

    private void progress(String lang, int percent) {
        synchronized (this) {
            if (!pending.containsKey(lang)) return;
            pending.put(lang, percent);
        }
        listener.onChange(lang, DOWNLOADING, percent, 0);
    }

    private void installed(String lang) {
        route.stop(lang);
        synchronized (this) {
            // Déjà annoncée (par la session de Google Play ou par la langue de l'appli)
            if (pending.remove(lang) == null) return;
        }
        Log.i(TAG, "voix arrivée : " + lang);
        listener.onChange(lang, INSTALLED, 100, 0);
        startNext(lang);
    }

    /** Google Play veut l'accord du joueur (gros téléchargement sur données mobiles…) */
    private void confirm(SplitInstallSessionState state) {
        Activity screen = activity.get();
        try {
            if (screen != null && manager.startConfirmationDialogForResult(state, screen, CONFIRM_REQUEST)) return;
        } catch (IntentSender.SendIntentException error) {
            Log.w(TAG, "confirmation de Google Play impossible", error);
        }
        for (String lang : state.languages()) failed(lang, -101);
    }
}
