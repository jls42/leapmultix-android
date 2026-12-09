package org.jls42.leapmultix;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.Test;

/** La voix demandée par la langue de l'appli, quand Google Play refuse de reconnaître l'appli */
public class AppLanguageRouteTest {

    private static final String PLAY = AppLanguageRoute.PLAY_STORE;

    @Test
    public void seulLeRefusNonPossedeePrendCeChemin() {
        assertTrue(AppLanguageRoute.applies(-15, 33, PLAY));
        assertTrue(AppLanguageRoute.applies(-15, 37, PLAY));
        // Réseau coupé, erreur inconnue, confirmation refusée : jamais la langue de l'appli
        assertFalse(AppLanguageRoute.applies(-6, 37, PLAY));
        assertFalse(AppLanguageRoute.applies(-100, 37, PLAY));
        assertFalse(AppLanguageRoute.applies(-101, 37, PLAY));
    }

    @Test
    public void avantAndroid13LaDemandeEchoueCommeAvant() {
        assertFalse(AppLanguageRoute.applies(-15, 32, PLAY));
        assertFalse(AppLanguageRoute.applies(-15, 24, PLAY));
    }

    @Test
    public void uneAppliQuiNeVientPasDuPlayStoreEchoueCommeAvant() {
        // Appli d'essai installée par adb, ou par un autre magasin : le refus est juste
        assertFalse(AppLanguageRoute.applies(-15, 37, null));
        assertFalse(AppLanguageRoute.applies(-15, 37, "com.android.shell"));
        assertFalse(AppLanguageRoute.applies(-15, 37, "org.fdroid.fdroid"));
    }

    @Test
    public void laLangueDuJeuSAjouteApresCelleDuTelephone() {
        List<String> tags = AppLanguageRoute.withLanguage(Collections.singletonList("fr-FR"), "it", false);
        assertEquals(Arrays.asList("fr-FR", "it"), tags);
    }

    @Test
    public void laLangueDuJeuPeutPasserEnTete() {
        List<String> tags = AppLanguageRoute.withLanguage(Collections.singletonList("fr-FR"), "it", true);
        assertEquals(Arrays.asList("it", "fr-FR"), tags);
    }

    @Test
    public void uneDeuxiemeLangueNEffacePasLaPremiere() {
        List<String> tags = AppLanguageRoute.withLanguage(Arrays.asList("fr-FR", "it"), "de", false);
        assertEquals(Arrays.asList("fr-FR", "it", "de"), tags);
    }

    @Test
    public void uneLangueDejaLaNeChangeRien() {
        assertNull(AppLanguageRoute.withLanguage(Arrays.asList("fr-FR", "it"), "it", false));
        // Même langue sous une autre région : déjà là aussi
        assertNull(AppLanguageRoute.withLanguage(Collections.singletonList("pt-BR"), "pt", false));
    }

    @Test
    public void uneLangueSeRetireQuelleQueSoitSaRegion() {
        assertEquals(Arrays.asList("fr-FR", "de"), AppLanguageRoute.withoutLanguage(Arrays.asList("fr-FR", "it-IT", "de"), "it"));
        assertEquals(Collections.emptyList(), AppLanguageRoute.withoutLanguage(Collections.singletonList("it"), "it"));
        assertEquals(Arrays.asList("fr-FR"), AppLanguageRoute.withoutLanguage(Arrays.asList("fr-FR"), "it"));
    }

    @Test
    public void leMorceauDeLaLangueSeLitParSonNom() {
        String[] splits = { "config.arm64_v8a", "config.de", "config.it", "config.xxhdpi" };
        assertTrue(AppLanguageRoute.hasLanguageSplit(splits, "it"));
        assertFalse(AppLanguageRoute.hasLanguageSplit(splits, "ar"));
        // « config.i » n'est pas une langue : le nom doit être exact
        assertFalse(AppLanguageRoute.hasLanguageSplit(splits, "i"));
        // Appli installée d'un seul bloc (essai local) : aucun morceau
        assertFalse(AppLanguageRoute.hasLanguageSplit(null, "it"));
    }

    @Test
    public void onAttendLaVoixJusquAuDelai() {
        assertEquals(AppLanguageRoute.Poll.LANDED, AppLanguageRoute.next(true, 0));
        assertEquals(AppLanguageRoute.Poll.LANDED, AppLanguageRoute.next(true, AppLanguageRoute.TIMEOUT_MS + 1));
        assertEquals(AppLanguageRoute.Poll.WAIT, AppLanguageRoute.next(false, AppLanguageRoute.TIMEOUT_MS - 1));
        assertEquals(AppLanguageRoute.Poll.GIVE_UP, AppLanguageRoute.next(false, AppLanguageRoute.TIMEOUT_MS));
    }
}
