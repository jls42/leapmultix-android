package org.jls42.leapmultix;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Demande à Google Play la voix d'une langue que le téléphone n'a pas reçue. Google Play ne
 * livre à l'installation que les ressources des langues du téléphone ; un joueur qui met le
 * jeu dans une autre langue (ou dont le téléphone n'est ni en français, ni en anglais, ni en
 * espagnol) obtient sa voix par ce téléchargement, une fois.
 *
 * Seules les langues que l'index des voix du jeu annonce se demandent (assets
 * public/voice/index.json : aucune dans une appli construite sans voix). Une seule demande à
 * la fois par langue ; après un échec (pas de réseau, appli installée hors de Google Play),
 * la suivante attend RETRY_MS : chaque phrase du jeu passe par ici tant que la voix manque.
 */
final class VoiceLanguages {

    static final long RETRY_MS = 10 * 60_000L;
    static final int CONFIRM_REQUEST = 4207;
    private static final String TAG = "LeapMultixVoix";
    private static final String INDEX_ASSET = "public/voice/index.json";

    private final SplitInstallManager manager;
    private final Set<String> offered;
    private final Set<String> pending = new HashSet<>();
    private final Map<String, Long> failedAt = new HashMap<>();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable onInstalled;
    private WeakReference<Activity> activity = new WeakReference<>(null);

    /**
     * @param app contexte de l'application
     * @param onInstalled appelé quand une langue vient d'arriver : ses clips sont à relire
     */
    VoiceLanguages(Context app, Runnable onInstalled) {
        this.manager = SplitInstallManagerFactory.create(app);
        this.offered = offeredLanguages(app);
        this.onInstalled = onInstalled;
        manager.registerListener(this::onState);
    }

    /** L'écran qui montrera la confirmation de Google Play, quand elle est exigée */
    void attach(Activity screen) {
        activity = new WeakReference<>(screen);
    }

    /** Langues dont l'index des voix du jeu annonce une voix */
    private static Set<String> offeredLanguages(Context app) {
        Set<String> languages = new HashSet<>();
        try (InputStream in = app.getAssets().open(INDEX_ASSET)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            for (int read = in.read(buffer); read >= 0; read = in.read(buffer)) {
                out.write(buffer, 0, read);
            }
            JSONObject entries = new JSONObject(new String(out.toByteArray(), StandardCharsets.UTF_8)).getJSONObject("languages");
            for (Iterator<String> names = entries.keys(); names.hasNext();) {
                languages.add(names.next());
            }
        } catch (IOException | JSONException error) {
            // Appli construite sans voix enregistrée : aucune langue à demander
            Log.i(TAG, "pas d'index des voix dans l'appli : aucune langue ne sera demandée");
        }
        return languages;
    }

    /**
     * Faut-il lancer une demande maintenant ?
     * @param failedAt heure du dernier échec pour cette langue, ou null
     */
    static boolean shouldRequest(boolean offered, boolean installed, boolean pending, Long failedAt, long now) {
        if (!offered || installed || pending) return false;
        return failedAt == null || now - failedAt >= RETRY_MS;
    }

    /** Le jeu a demandé un clip de cette langue et l'appli ne l'a pas : la demander à Google Play */
    void want(String lang) {
        long now = System.currentTimeMillis();
        synchronized (this) {
            boolean installed = manager.getInstalledLanguages().contains(lang);
            if (!shouldRequest(offered.contains(lang), installed, pending.contains(lang), failedAt.get(lang), now)) return;
            pending.add(lang);
        }
        main.post(() -> start(lang));
    }

    private void start(String lang) {
        SplitInstallRequest request = SplitInstallRequest.newBuilder().addLanguage(Locale.forLanguageTag(lang)).build();
        Log.i(TAG, "voix demandée à Google Play : " + lang);
        manager.startInstall(request).addOnFailureListener(error -> failed(lang, String.valueOf(error.getMessage())));
    }

    private void failed(String lang, String reason) {
        Log.w(TAG, "voix non obtenue (" + lang + ") : " + reason);
        synchronized (this) {
            pending.remove(lang);
            failedAt.put(lang, System.currentTimeMillis());
        }
    }

    private void onState(SplitInstallSessionState state) {
        switch (state.status()) {
            case SplitInstallSessionStatus.INSTALLED:
                for (String lang : state.languages()) installed(lang);
                break;
            case SplitInstallSessionStatus.FAILED:
            case SplitInstallSessionStatus.CANCELED:
                for (String lang : state.languages()) failed(lang, "état " + state.status() + ", erreur " + state.errorCode());
                break;
            case SplitInstallSessionStatus.REQUIRES_USER_CONFIRMATION:
                confirm(state);
                break;
            default:
                // En attente, en téléchargement, en installation : rien à faire
                break;
        }
    }

    private void installed(String lang) {
        Log.i(TAG, "voix arrivée : " + lang);
        synchronized (this) {
            pending.remove(lang);
            failedAt.remove(lang);
        }
        onInstalled.run();
    }

    /** Google Play veut l'accord du joueur (gros téléchargement sur données mobiles…) */
    private void confirm(SplitInstallSessionState state) {
        Activity screen = activity.get();
        if (screen == null) return;
        try {
            manager.startConfirmationDialogForResult(state, screen, CONFIRM_REQUEST);
        } catch (IntentSender.SendIntentException error) {
            for (String lang : state.languages()) failed(lang, "confirmation impossible");
        }
    }
}
