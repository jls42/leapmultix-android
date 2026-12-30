package org.jls42.leapmultix;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Demande d'une voix à Google Play : quand la lancer, et la part déjà téléchargée */
public class VoiceLanguagesTest {

    @Test
    public void langueAbsente_demandeeUneSeuleFoisALaFois() {
        assertTrue(VoiceLanguages.shouldRequest(false, false));
        // Déjà là, ou déjà demandée : rien
        assertFalse(VoiceLanguages.shouldRequest(true, false));
        assertFalse(VoiceLanguages.shouldRequest(false, true));
    }

    @Test
    public void partTelechargee_deZeroACent() {
        assertEquals(0, VoiceLanguages.percent(0, 0));
        assertEquals(0, VoiceLanguages.percent(500, 0));
        assertEquals(50, VoiceLanguages.percent(36_000_000L, 72_000_000L));
        assertEquals(100, VoiceLanguages.percent(72_000_000L, 72_000_000L));
        assertEquals(100, VoiceLanguages.percent(80_000_000L, 72_000_000L));
    }
}
