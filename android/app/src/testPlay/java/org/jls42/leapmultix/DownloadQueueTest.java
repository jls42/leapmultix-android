package org.jls42.leapmultix;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Une seule voix demandée à Google Play à la fois, les autres attendent leur tour */
public class DownloadQueueTest {

    @Test
    public void laPremiereLanguePartTouteSeule() {
        DownloadQueue queue = new DownloadQueue();
        assertTrue(queue.request("de"));
        assertEquals("de", queue.active());
    }

    @Test
    public void uneSecondeLangueAttendLaFinDeLaPremiere() {
        DownloadQueue queue = new DownloadQueue();
        queue.request("de");
        assertFalse(queue.request("ar"));
        assertTrue(queue.isWaiting("ar"));
        assertEquals("de", queue.active());
        // L'allemand arrive (ou échoue) : l'arabe part
        assertEquals("ar", queue.finish("de"));
        assertEquals("ar", queue.active());
        assertFalse(queue.isWaiting("ar"));
        assertNull(queue.finish("ar"));
        assertNull(queue.active());
    }

    @Test
    public void lesLanguesPartentDansLOrdreDeLaDemande() {
        DownloadQueue queue = new DownloadQueue();
        queue.request("de");
        queue.request("it");
        queue.request("ja");
        assertEquals("it", queue.finish("de"));
        assertEquals("ja", queue.finish("it"));
        assertNull(queue.finish("ja"));
    }

    @Test
    public void uneLangueDejaDemandeeNeSeRedemandePas() {
        DownloadQueue queue = new DownloadQueue();
        queue.request("de");
        queue.request("ar");
        assertFalse(queue.request("de"));
        assertFalse(queue.request("ar"));
        assertEquals("ar", queue.finish("de"));
        assertNull(queue.finish("ar"));
    }

    @Test
    public void uneLangueQuiAttendEtArriveDAilleursSortDeLaFile() {
        DownloadQueue queue = new DownloadQueue();
        queue.request("de");
        queue.request("ar");
        queue.request("it");
        // L'arabe arrive par les langues du téléphone avant son tour
        assertNull(queue.finish("ar"));
        assertFalse(queue.isWaiting("ar"));
        assertEquals("it", queue.finish("de"));
    }
}
