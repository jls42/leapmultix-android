package org.jls42.leapmultix;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContextWrapper;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.google.android.play.core.appupdate.testing.FakeAppUpdateManager;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * Mise à jour par l'écran de Google Play : proposée, refusée, interrompue puis reprise, ou
 * absente. Le faux gestionnaire de Google Play (FakeAppUpdateManager) joue le Play Store.
 */
public class UpdatePromptTest {

    private static final long REFUSED_AT = 1_800_000_000_000L;
    private static final long HOUR = 3_600_000L;
    private static final int NEXT = 12900;

    /** Refus gardés en mémoire, à la place des préférences de l'appli */
    private static final class MemoryDeclines implements UpdatePrompt.Declines {

        int version;
        long at;

        @Override
        public int version() {
            return version;
        }

        @Override
        public long at() {
            return at;
        }

        @Override
        public void remember(int version, long at) {
            this.version = version;
            this.at = at;
        }
    }

    /** Faux Play Store qui compte les écrans de mise à jour immédiate ouverts par l'appli */
    private static final class CountingPlay extends FakeAppUpdateManager {

        int immediateStarts;

        CountingPlay() {
            super(new ContextWrapper(null));
        }

        @Override
        public boolean startUpdateFlowForResult(
            AppUpdateInfo info,
            ActivityResultLauncher<IntentSenderRequest> launcher,
            AppUpdateOptions options
        ) {
            if (options.appUpdateType() == AppUpdateType.IMMEDIATE) immediateStarts++;
            return super.startUpdateFlowForResult(info, launcher, options);
        }
    }

    private MockedStatic<PendingIntent> intents;
    private CountingPlay play;
    private MemoryDeclines declines;
    private long now;
    private boolean gone;

    @Before
    public void setUp() {
        // Google Play n'autorise une mise à jour que s'il fournit l'intention qui l'ouvre
        intents = Mockito.mockStatic(PendingIntent.class);
        intents.when(() -> PendingIntent.getBroadcast(any(), anyInt(), any(), anyInt())).thenReturn(mock(PendingIntent.class));
        play = new CountingPlay();
        declines = new MemoryDeclines();
        now = REFUSED_AT;
        gone = false;
    }

    @After
    public void tearDown() {
        intents.close();
    }

    /** Une appli lancée : les réponses de Google Play sont traitées tout de suite */
    private UpdatePrompt launch() {
        return new UpdatePrompt(play, null, declines, () -> gone, () -> now, Runnable::run);
    }

    @Test
    public void versionPlusRecente_ecranDeGooglePlayOuvert() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        launch().checkAtLaunch();
        assertEquals(1, play.immediateStarts);
        assertTrue(play.isImmediateFlowVisible());
        assertFalse(play.isConfirmationDialogVisible());
    }

    @Test
    public void aucuneMiseAJour_rienNeSOuvre() {
        play.setUpdateNotAvailable();
        UpdatePrompt prompt = launch();
        prompt.checkAtLaunch();
        prompt.resumeIfStalled();
        assertFalse(play.isImmediateFlowVisible());
    }

    @Test
    public void miseAJourImmediateRefuseeParGoogle_rienNeSOuvre() {
        // Google Play n'autorise que la mise à jour souple pour cette version
        play.setUpdateAvailable(NEXT, AppUpdateType.FLEXIBLE);
        launch().checkAtLaunch();
        assertFalse(play.isImmediateFlowVisible());
        assertFalse(play.isConfirmationDialogVisible());
    }

    @Test
    public void refusee_pasReproposeeAvantLeDelai_puisReproposee() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        UpdatePrompt prompt = launch();
        prompt.checkAtLaunch();
        play.userRejectsUpdate();
        prompt.onAnswer(Activity.RESULT_CANCELED);
        assertEquals(NEXT, declines.version);
        assertFalse(play.isImmediateFlowVisible());

        now = REFUSED_AT + HOUR;
        launch().checkAtLaunch();
        assertFalse(play.isImmediateFlowVisible());

        now = REFUSED_AT + UpdatePrompt.ASK_AGAIN_MS;
        launch().checkAtLaunch();
        assertTrue(play.isImmediateFlowVisible());
    }

    @Test
    public void enEchec_traiteeCommeUnRefus() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        UpdatePrompt prompt = launch();
        prompt.checkAtLaunch();
        // ActivityResult.RESULT_IN_APP_UPDATE_FAILED de Google Play
        prompt.onAnswer(1);
        assertEquals(NEXT, declines.version);
        assertEquals(REFUSED_AT, declines.at);
    }

    @Test
    public void acceptee_rienNEstRetenuCommeRefus() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        UpdatePrompt prompt = launch();
        prompt.checkAtLaunch();
        play.userAcceptsUpdate();
        prompt.onAnswer(Activity.RESULT_OK);
        assertEquals(0, declines.version);
    }

    @Test
    public void accepteePuisInterrompue_repriseAuRetour() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        launch().checkAtLaunch();
        assertEquals(1, play.immediateStarts);
        play.userAcceptsUpdate();
        play.downloadStarts();
        assertEquals(UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS, availability());

        // Retour au premier plan, même après un refus récent : l'écran de Google Play rouvre
        declines.remember(NEXT, now);
        launch().resumeIfStalled();
        assertEquals(2, play.immediateStarts);
    }

    @Test
    public void interrompue_auLancement_reprisePasDeuxFois() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        launch().checkAtLaunch();
        play.userAcceptsUpdate();
        play.downloadStarts();
        // Au lancement, onResume la reprend ; l'invite qui suit le jeu affiché ne la rouvre pas
        UpdatePrompt prompt = launch();
        prompt.resumeIfStalled();
        prompt.checkAtLaunch();
        assertEquals(2, play.immediateStarts);
    }

    @Test
    public void retourAuPremierPlan_sansMiseAJourEnCours_rienNeSOuvre() {
        // Une version existe, mais l'invite n'a lieu qu'au lancement, une fois le jeu affiché
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        launch().resumeIfStalled();
        assertEquals(0, play.immediateStarts);
        assertFalse(play.isImmediateFlowVisible());
    }

    @Test
    public void appliFermee_rienNeSOuvre() {
        play.setUpdateAvailable(NEXT, AppUpdateType.IMMEDIATE);
        gone = true;
        launch().checkAtLaunch();
        assertFalse(play.isImmediateFlowVisible());
    }

    private int availability() {
        int[] seen = { -1 };
        play.getAppUpdateInfo().addOnSuccessListener(Runnable::run, info -> seen[0] = info.updateAvailability());
        return seen[0];
    }

    @Test
    public void refuseeAlInstant_pasDeNouvelleInvite() {
        assertTrue(UpdatePrompt.declinedRecently(10500, REFUSED_AT, 10500, REFUSED_AT + HOUR));
        assertTrue(UpdatePrompt.declinedRecently(10500, REFUSED_AT, 10500, REFUSED_AT + UpdatePrompt.ASK_AGAIN_MS - 1));
    }

    @Test
    public void delaiPasse_inviteDeNouveau() {
        assertFalse(UpdatePrompt.declinedRecently(10500, REFUSED_AT, 10500, REFUSED_AT + UpdatePrompt.ASK_AGAIN_MS));
    }

    @Test
    public void versionPlusRecente_inviteToutDeSuite() {
        assertFalse(UpdatePrompt.declinedRecently(10500, REFUSED_AT, 10600, REFUSED_AT + HOUR));
    }

    @Test
    public void jamaisRefusee_ouHorlogeReculee_invite() {
        assertFalse(UpdatePrompt.declinedRecently(0, 0, 10500, REFUSED_AT));
        assertFalse(UpdatePrompt.declinedRecently(10500, REFUSED_AT, 10500, REFUSED_AT - HOUR));
    }

    @Test
    public void telechargementEnCours_pasDeSecondeInvite() {
        assertTrue(UpdatePrompt.inProgress(InstallStatus.PENDING));
        assertTrue(UpdatePrompt.inProgress(InstallStatus.DOWNLOADING));
        assertTrue(UpdatePrompt.inProgress(InstallStatus.INSTALLING));
        assertFalse(UpdatePrompt.inProgress(InstallStatus.UNKNOWN));
        assertFalse(UpdatePrompt.inProgress(InstallStatus.DOWNLOADED));
        assertFalse(UpdatePrompt.inProgress(InstallStatus.FAILED));
        assertFalse(UpdatePrompt.inProgress(InstallStatus.CANCELED));
    }

    @Test
    public void interrompue_seulementQuandGoogleLaDitEnCours() {
        assertTrue(UpdatePrompt.stalled(UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS));
        assertFalse(UpdatePrompt.stalled(UpdateAvailability.UPDATE_AVAILABLE));
        assertFalse(UpdatePrompt.stalled(UpdateAvailability.UPDATE_NOT_AVAILABLE));
        assertFalse(UpdatePrompt.stalled(UpdateAvailability.UNKNOWN));
    }
}
