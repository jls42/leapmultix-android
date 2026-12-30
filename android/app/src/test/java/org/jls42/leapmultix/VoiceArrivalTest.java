package org.jls42.leapmultix;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Voix annoncée installée : elle n'est dite prête au jeu qu'une fois lisible */
public class VoiceArrivalTest {

    @Test
    public void langueInstallee_annonceeSeulementUneFoisLisible() {
        assertEquals(VoiceArrival.ANNOUNCE, VoiceArrival.next(true, 1));
        assertEquals(VoiceArrival.ANNOUNCE, VoiceArrival.next(true, VoiceArrival.TRIES));
        assertEquals(VoiceArrival.RETRY, VoiceArrival.next(false, 1));
        assertEquals(VoiceArrival.RETRY, VoiceArrival.next(false, VoiceArrival.TRIES - 1));
        assertEquals(VoiceArrival.RECREATE, VoiceArrival.next(false, VoiceArrival.TRIES));
        // Dix secondes d'attente au plus avant de recréer l'écran
        assertEquals(10_000, VoiceArrival.TRIES * VoiceArrival.DELAY_MS);
    }
}
