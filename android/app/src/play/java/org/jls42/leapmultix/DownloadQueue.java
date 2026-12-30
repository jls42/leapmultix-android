package org.jls42.leapmultix;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * File des voix demandées à Google Play : une seule demande à la fois. Une langue demandée
 * pendant qu'une autre se télécharge attend son tour ; elle part quand la précédente est
 * arrivée ou a échoué. Deux demandes simultanées échouaient (le joueur qui change de langue
 * pendant un téléchargement voyait un échec), et la langue propre de l'appli, chemin de repli
 * sur Android 13 et plus, ne peut de toute façon en porter qu'une.
 *
 * Sans Android : la classe ne fait que tenir l'ordre, VoiceLanguages lance les demandes.
 */
final class DownloadQueue {

    private final Deque<String> waiting = new ArrayDeque<>();
    private String active;

    /**
     * Une langue est demandée.
     * @return vrai si elle part tout de suite, faux si elle attend (ou attend déjà)
     */
    synchronized boolean request(String lang) {
        if (lang.equals(active) || waiting.contains(lang)) return false;
        if (active == null) {
            active = lang;
            return true;
        }
        waiting.addLast(lang);
        return false;
    }

    /**
     * La langue en cours est arrivée ou a échoué.
     * @return la langue suivante, qui part maintenant, ou null
     */
    synchronized String finish(String lang) {
        if (lang.equals(active)) {
            active = waiting.pollFirst();
            return active;
        }
        // Une langue qui attendait et qui arrive d'ailleurs (langues du téléphone) sort de la file
        waiting.remove(lang);
        return null;
    }

    /** Langue dont la demande est en cours, ou null */
    synchronized String active() {
        return active;
    }

    /** Une langue attend-elle son tour ? */
    synchronized boolean isWaiting(String lang) {
        return waiting.contains(lang);
    }
}
