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

    @Test
    public void langueInstallee_annonceeSeulementUneFoisLisible() {
        assertEquals(VoiceLanguages.AfterInstall.ANNOUNCE, VoiceLanguages.afterInstall(true, 1));
        assertEquals(VoiceLanguages.AfterInstall.ANNOUNCE, VoiceLanguages.afterInstall(true, VoiceLanguages.READ_TRIES));
        assertEquals(VoiceLanguages.AfterInstall.RETRY, VoiceLanguages.afterInstall(false, 1));
        assertEquals(VoiceLanguages.AfterInstall.RETRY, VoiceLanguages.afterInstall(false, VoiceLanguages.READ_TRIES - 1));
        assertEquals(VoiceLanguages.AfterInstall.RECREATE, VoiceLanguages.afterInstall(false, VoiceLanguages.READ_TRIES));
        // Dix secondes d'attente au plus avant de recréer l'écran
        assertEquals(10_000, VoiceLanguages.READ_TRIES * VoiceLanguages.READ_DELAY_MS);
    }

    @Test
    public void fichierTropCourt_erreurPlutotQuunClipTronque() {
        byte[] packed = { 10, 11, 12 };
        assertThrows(IOException.class, () -> VoiceClips.slice(new ByteArrayInputStream(packed), 2, 4));
        assertThrows(IOException.class, () -> VoiceClips.slice(new ByteArrayInputStream(packed), 9, 1));
    }
}
