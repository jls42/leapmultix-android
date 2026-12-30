package org.jls42.leapmultix;

import android.app.LocaleManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Second chemin vers la voix d'une langue, quand Google Play refuse la demande de l'appli en
 * disant qu'elle ne lui appartient pas (erreur -15, APP_NOT_OWNED), alors qu'elle vient bien du
 * Play Store : vu sur un Pixel sous Android 17, refus rendu sur place en quelques millisecondes.
 *
 * Depuis Android 13, l'appli a sa propre liste de langues (LocaleManager). Y ajouter la langue
 * du jeu suffit pour que Google Play livre ses ressources, donc sa voix (mesuré sur ce Pixel le
 * 9/12/2026, livraison « app_language_change »). Ce chemin ne donne aucun avancement : l'appli
 * relit la liste des morceaux installés jusqu'à l'arrivée de celui de la langue, ou jusqu'au
 * délai. Voix arrivée : la langue reste dans la liste (la retirer pourrait faire repartir la
 * voix). Délai passé : la liste d'avant revient, pour qu'un nouvel essai soit de nouveau un
 * changement, le seul signal que Google Play suit.
 */
final class AppLanguageRoute {

    /** Code de Google Play : « l'appli n'a pas été installée par Google Play » */
    static final int NOT_OWNED = -15;
    /** Android 13 : première version avec une liste de langues propre à chaque appli */
    static final int FIRST_SDK = 33;
    /** Le Play Store : seule une appli qu'il a installée peut recevoir la voix par ce chemin */
    static final String PLAY_STORE = "com.android.vending";
    /** Une voix pèse de 50 à 90 Mo : 8 s en Wi-Fi le 9/12, bien plus en données mobiles */
    static final long TIMEOUT_MS = 180_000;
    static final long POLL_MS = 2_000;
    /**
     * La langue du jeu se place après celles de l'appli : l'interface d'Android ne change pas
     * de langue. À passer en tête si Google Play ne livre que la première langue de la liste.
     */
    static final boolean WANTED_FIRST = false;
    private static final String TAG = "LeapMultixVoix";

    /** Ce que l'appli fait à chaque relecture */
    enum Poll { LANDED, WAIT, GIVE_UP }

    /** Fin du chemin : landed vaut vrai quand la voix est arrivée, faux après le délai */
    interface Outcome {
        void done(String lang, boolean landed);
    }

    private final Context app;
    private final Handler main = new Handler(Looper.getMainLooper());
    private String watched;
    private long startedAt;
    /** Langues propres à l'appli avant la demande, remises si la voix n'arrive pas */
    private LocaleList before;

    AppLanguageRoute(Context app) {
        this.app = app;
    }

    /**
     * Ce chemin ne sert qu'après ce refus-là, depuis Android 13, et pour une appli installée par
     * le Play Store : ailleurs (appli d'essai), le refus est juste et rien n'arriverait
     * @param installer appli qui a installé celle-ci (null si inconnue)
     */
    static boolean applies(int errorCode, int sdk, String installer) {
        return errorCode == NOT_OWNED && sdk >= FIRST_SDK && PLAY_STORE.equals(installer);
    }

    /** Ce refus de Google Play passe-t-il par la langue de l'appli, sur ce téléphone ? */
    boolean takes(int errorCode) {
        if (Build.VERSION.SDK_INT < FIRST_SDK) return false;
        return applies(errorCode, Build.VERSION.SDK_INT, installer());
    }

    /**
     * La liste de langues de l'appli avec celle du jeu en plus, sans doublon
     * @param current langues de l'appli (ou, sans liste propre, celle du téléphone)
     * @param lang langue du jeu, deux lettres
     * @param wantedFirst vrai pour la mettre en tête
     * @return la nouvelle liste, ou null quand la langue y est déjà
     */
    static List<String> withLanguage(List<String> current, String lang, boolean wantedFirst) {
        for (String tag : current) {
            if (Locale.forLanguageTag(tag).getLanguage().equals(lang)) return null;
        }
        List<String> tags = new ArrayList<>(current);
        if (wantedFirst) tags.add(0, lang);
        else tags.add(lang);
        return tags;
    }

    /** La liste sans cette langue (quelle que soit sa région) */
    static List<String> withoutLanguage(List<String> current, String lang) {
        List<String> tags = new ArrayList<>();
        for (String tag : current) {
            if (!Locale.forLanguageTag(tag).getLanguage().equals(lang)) tags.add(tag);
        }
        return tags;
    }

    /** Le morceau de cette langue fait-il partie de l'appli installée ? (« config.it ») */
    static boolean hasLanguageSplit(String[] splitNames, String lang) {
        if (splitNames == null) return false;
        String wanted = "config." + lang;
        for (String name : splitNames) {
            if (wanted.equals(name)) return true;
        }
        return false;
    }

    static Poll next(boolean landed, long elapsedMs) {
        if (landed) return Poll.LANDED;
        return elapsedMs < TIMEOUT_MS ? Poll.WAIT : Poll.GIVE_UP;
    }

    /** Ajoute la langue à celles de l'appli, puis attend sa voix. Une seule langue à la fois */
    void request(String lang, Outcome outcome) {
        if (Build.VERSION.SDK_INT < FIRST_SDK) {
            outcome.done(lang, false);
            return;
        }
        LocaleManager locales = app.getSystemService(LocaleManager.class);
        before = locales.getApplicationLocales();
        List<String> current = currentTags(locales);
        List<String> tags = withLanguage(current, lang, WANTED_FIRST);
        if (tags == null) {
            // Déjà dans la liste, sans sa voix : la retirer d'abord, pour que Google Play voie un changement
            tags = current;
            locales.setApplicationLocales(localeList(withoutLanguage(current, lang)));
        }
        Log.i(TAG, "voix demandée par la langue de l'appli : " + tags);
        locales.setApplicationLocales(localeList(tags));
        watched = lang;
        startedAt = SystemClock.elapsedRealtime();
        main.postDelayed(() -> poll(lang, outcome), POLL_MS);
    }

    /** La voix est arrivée par la session de Google Play : plus rien à relire */
    void stop(String lang) {
        if (lang.equals(watched)) watched = null;
    }

    private void poll(String lang, Outcome outcome) {
        if (!lang.equals(watched)) return;
        switch (next(landed(lang), SystemClock.elapsedRealtime() - startedAt)) {
            case LANDED:
                watched = null;
                Log.i(TAG, "voix arrivée par la langue de l'appli : " + lang);
                outcome.done(lang, true);
                break;
            case GIVE_UP:
                watched = null;
                Log.w(TAG, "voix toujours absente après " + TIMEOUT_MS / 1000 + " s : " + lang + ", langues d'avant remises");
                restoreBefore();
                outcome.done(lang, false);
                break;
            default:
                main.postDelayed(() -> poll(lang, outcome), POLL_MS);
                break;
        }
    }

    /** Langues propres à l'appli, sinon la première du téléphone */
    @RequiresApi(FIRST_SDK)
    private static List<String> currentTags(LocaleManager locales) {
        LocaleList own = locales.getApplicationLocales();
        List<String> tags = new ArrayList<>();
        if (own.isEmpty()) {
            LocaleList phone = locales.getSystemLocales();
            if (!phone.isEmpty()) tags.add(phone.get(0).toLanguageTag());
            return tags;
        }
        for (int i = 0; i < own.size(); i++) tags.add(own.get(i).toLanguageTag());
        return tags;
    }

    private static LocaleList localeList(List<String> tags) {
        return LocaleList.forLanguageTags(String.join(",", tags));
    }

    private void restoreBefore() {
        if (Build.VERSION.SDK_INT < FIRST_SDK || before == null) return;
        app.getSystemService(LocaleManager.class).setApplicationLocales(before);
    }

    /** L'appli qui a installé celle-ci (le Play Store, ou rien pour une appli d'essai) */
    @RequiresApi(FIRST_SDK)
    private String installer() {
        try {
            return app.getPackageManager().getInstallSourceInfo(app.getPackageName()).getInstallingPackageName();
        } catch (PackageManager.NameNotFoundException error) {
            // Impossible pour l'appli elle-même ; inconnue, elle ne prend pas ce chemin
            return null;
        }
    }

    private boolean landed(String lang) {
        try {
            PackageInfo info = app.getPackageManager().getPackageInfo(app.getPackageName(), 0);
            return hasLanguageSplit(info.splitNames, lang);
        } catch (PackageManager.NameNotFoundException error) {
            // Impossible pour l'appli elle-même ; sans réponse, on attend le délai
            return false;
        }
    }
}
