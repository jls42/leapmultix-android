package org.jls42.leapmultix;

/**
 * Ce qui suit l'annonce « installée » d'une voix. Google Play annonce une langue installée avant
 * que l'appli déjà lancée voie ses ressources : la voix n'est dite prête qu'une fois lisible.
 * Passé TRIES essais, l'écran est recréé, comme Google le demande pour une langue téléchargée.
 */
enum VoiceArrival {
    ANNOUNCE,
    RETRY,
    RECREATE;

    /** Essais de lecture d'une voix annoncée installée, espacés de DELAY_MS : 10 s en tout */
    static final int TRIES = 40;
    static final long DELAY_MS = 250;

    /** @param attempt numéro de l'essai, à partir de 1 */
    static VoiceArrival next(boolean readable, int attempt) {
        if (readable) return ANNOUNCE;
        return attempt < TRIES ? RETRY : RECREATE;
    }
}
