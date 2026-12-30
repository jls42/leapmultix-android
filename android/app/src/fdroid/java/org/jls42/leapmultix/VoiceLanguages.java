package org.jls42.leapmultix;

import android.app.Activity;
import android.content.Context;

/**
 * Variante F-Droid : les voix enregistrées que l'appli possède sont toutes dans son APK, et rien ne
 * se télécharge. Pour une langue sans voix, le jeu lit avec la voix de l'appareil (SpeechPlugin).
 */
final class VoiceLanguages implements VoiceDownloads {

    VoiceLanguages(Context app) {
        // Aucun téléchargement à préparer
    }

    @Override
    public void listen(Listener changes) {
        // Aucun changement à annoncer : une voix est dans l'APK, ou n'existe pas
    }

    @Override
    public void attach(Activity screen) {
        // Aucune confirmation à montrer
    }

    @Override
    public int percentOf(String lang) {
        return -1;
    }

    @Override
    public boolean download(String lang, boolean installed) {
        return false;
    }
}
