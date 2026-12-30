package org.jls42.leapmultix;

import android.app.Activity;

/**
 * Ce que l'appli sait faire pour obtenir la voix d'une langue que le téléphone n'a pas. Chaque
 * variante de l'appli a sa réponse, dans une classe du même nom (VoiceLanguages) : celle de Google
 * Play la télécharge (src/play), celle de F-Droid n'a rien à télécharger (src/fdroid).
 */
interface VoiceDownloads {
    String DOWNLOADING = "downloading";
    String INSTALLED = "installed";
    String FAILED = "failed";

    /** Reçoit chaque changement d'une langue demandée */
    interface Listener {
        /**
         * @param state DOWNLOADING, INSTALLED ou FAILED
         * @param percent part téléchargée, de 0 à 100
         * @param errorCode code d'erreur de Google Play après un échec, 0 sinon
         */
        void onChange(String lang, String state, int percent, int errorCode);
    }

    void listen(Listener changes);

    /** L'écran qui montrera une confirmation, quand elle est exigée */
    void attach(Activity screen);

    /** Part téléchargée d'une langue en cours de téléchargement (0 à 100), ou -1 */
    int percentOf(String lang);

    /**
     * Demande la voix de cette langue.
     * @param installed vrai quand l'appli a déjà cette voix
     * @return faux quand rien n'a été lancé (déjà là, demande en cours, ou rien à télécharger)
     */
    boolean download(String lang, boolean installed);
}
