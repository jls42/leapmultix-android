package org.jls42.leapmultix;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.junit.Test;

/** Voix par langue : l'adresse d'un clip, et sa lecture dans le fichier où ils sont bout à bout */
public class VoiceClipsTest {

    private static final long NOW = 1_800_000_000_000L;

    @Test
    public void adresseDunClip_langueVersionEtNom() {
        VoiceClipPath path = VoiceClipPath.parse("/voice/fr/lucie-v3-3/1wqzx0wr4zi.ogg");
        assertNotNull(path);
        assertEquals("fr", path.lang);
        assertEquals("lucie-v3-3", path.version);
        assertEquals("1wqzx0wr4zi", path.clip);
    }

    @Test
    public void autreAdresse_pasUnClip() {
        assertNull(VoiceClipPath.parse(null));
        assertNull(VoiceClipPath.parse("/voice/index.json"));
        assertNull(VoiceClipPath.parse("/voice/fr/lucie-v3-3/1wqzx0wr4zi.mp3"));
        assertNull(VoiceClipPath.parse("/voice/fra/lucie-v3-3/1wqzx0wr4zi.ogg"));
        assertNull(VoiceClipPath.parse("/voice/fr/../secret/1wqzx0wr4zi.ogg"));
        assertNull(VoiceClipPath.parse("/voice/fr/lucie-v3-3/sous/1wqzx0wr4zi.ogg"));
        assertNull(VoiceClipPath.parse("/assets/voice/fr/lucie-v3-3/1wqzx0wr4zi.ogg"));
    }

    @Test
    public void tranche_lesOctetsDuClipEtRienDautre() throws IOException {
        byte[] packed = { 10, 11, 12, 20, 21, 30, 31, 32, 33 };
        assertArrayEquals(new byte[] { 10, 11, 12 }, VoiceClips.slice(new ByteArrayInputStream(packed), 0, 3));
        assertArrayEquals(new byte[] { 20, 21 }, VoiceClips.slice(new ByteArrayInputStream(packed), 3, 2));
        assertArrayEquals(new byte[] { 30, 31, 32, 33 }, VoiceClips.slice(new ByteArrayInputStream(packed), 5, 4));
    }

    @Test
    public void langueAbsente_demandeeUneFois() {
        assertTrue(VoiceLanguages.shouldRequest(true, false, false, null, NOW));
        // Déjà là, déjà demandée, ou pas une langue du jeu : rien
        assertFalse(VoiceLanguages.shouldRequest(true, true, false, null, NOW));
        assertFalse(VoiceLanguages.shouldRequest(true, false, true, null, NOW));
        assertFalse(VoiceLanguages.shouldRequest(false, false, false, null, NOW));
    }

    @Test
    public void apresUnEchec_laDemandeSuivanteAttend() {
        assertFalse(VoiceLanguages.shouldRequest(true, false, false, NOW - 1, NOW));
        assertFalse(VoiceLanguages.shouldRequest(true, false, false, NOW - VoiceLanguages.RETRY_MS + 1, NOW));
        assertTrue(VoiceLanguages.shouldRequest(true, false, false, NOW - VoiceLanguages.RETRY_MS, NOW));
    }

    @Test
    public void fichierTropCourt_erreurPlutotQuunClipTronque() {
        byte[] packed = { 10, 11, 12 };
        assertThrows(IOException.class, () -> VoiceClips.slice(new ByteArrayInputStream(packed), 2, 4));
        assertThrows(IOException.class, () -> VoiceClips.slice(new ByteArrayInputStream(packed), 9, 1));
    }
}
