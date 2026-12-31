package org.jls42.leapmultix;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.Bridge;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebChromeClient;
import com.getcapacitor.BridgeWebViewClient;
import com.getcapacitor.WebViewListener;

/**
 * Au lancement, après l'écran du système (le panda), l'image de bienvenue en portrait couvre
 * le jeu pendant qu'il se charge, puis s'efface en fondu : au moins MIN_MS à l'écran, retirée
 * dès que la page est chargée, et au plus tard après MAX_MS.
 *
 * Plein écran des jeux d'Arcade : le jeu le demande à la page (API Fullscreen), et la WebView
 * le transmet à l'appli (onShowCustomView). Le client de Capacitor le refusait aussitôt ;
 * celui-ci pose la vue plein écran par-dessus tout, la retire à la sortie, et le bouton retour
 * quitte d'abord le plein écran.
 *
 * Bouton retour : hors plein écran, l'appli demande au jeu de revenir à l'écran précédent
 * (événement « backbutton » envoyé à la page, que le jeu annule quand il a reculé). Sur le
 * premier écran, pendant l'image de bienvenue ou sans réponse du jeu, l'appli se ferme comme
 * avant.
 *
 * Voix enregistrée : rangée par langue dans les ressources de l'appli, elle est servie au jeu
 * à l'adresse où il la demande (VoiceClips). La page et son service worker n'envoient pas
 * leurs requêtes par le même chemin : les deux sont branchés (serveVoice).
 *
 * Mise à jour : une fois l'image de bienvenue partie, Google Play propose la version plus récente
 * s'il y en a une, sur son propre écran ; une mise à jour acceptée puis interrompue reprend au
 * retour au premier plan (UpdatePrompt). Dans la variante F-Droid, le jeu ne demande rien : les
 * mises à jour passent par l'appli F-Droid.
 */
public class MainActivity extends BridgeActivity {

    private static final long MIN_MS = 1200;
    private static final long MAX_MS = 6000;
    private static final long FADE_MS = 350;
    // Le jeu répond en quelques millisecondes ; passé ce délai (page bloquée), l'appli se ferme
    private static final long BACK_ANSWER_MS = 1000;
    // Vrai quand le jeu a reculé d'un écran : il a annulé l'événement
    private static final String BACK_SCRIPT =
        "!document.dispatchEvent(new Event('backbutton',{cancelable:true}))";
    // Bleu nuit des bords de l'image : sur un écran plus allongé qu'elle, les bandes s'y fondent
    private static final int SPACE_COLOR = Color.rgb(0x00, 0x06, 0x1a);

    private ImageView welcome;
    private long shownAt;
    private FullscreenChromeClient chromeClient;
    private UpdatePrompt updatePrompt;
    private VoiceClips voiceClips;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        // Les ressources d'une langue téléchargée après l'installation (la voix : VoiceLanguages)
        SplitResources.attachTo(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Mise à jour acceptée, puis appli quittée pendant l'écran de Google Play : elle reprend
        if (updatePrompt != null) updatePrompt.resumeIfStalled();
    }

    /**
     * L'appli revient au premier plan, ou une fenêtre du système se ferme (clavier, choix d'un
     * fichier, mise à jour) : les barres d'Android se masquent de nouveau.
     */
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemBars();
    }

    /**
     * Barres masquées dès le lancement par Capacitor (SystemBars, capacitor.config.json), mais
     * avec la règle par défaut d'Android : un glissement depuis le bord les ramenait pour de bon,
     * et « Récents » restait sous le doigt de l'enfant qui visait le bas du jeu. Avec
     * celle-ci, elles repartent seules au bout de quelques secondes.
     */
    private void hideSystemBars() {
        WindowInsetsControllerCompat bars = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        bars.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        bars.hide(WindowInsetsCompat.Type.systemBars());
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Avant super.onCreate : le pont de Capacitor annonce ses plugins à la page en démarrant
        registerPlugin(FilesPlugin.class);
        registerPlugin(SpeechPlugin.class);
        registerPlugin(VoicePlugin.class);
        super.onCreate(savedInstanceState);
        updatePrompt = new UpdatePrompt(this);
        if (getBridge() != null) {
            serveVoice(getBridge());
            chromeClient = new FullscreenChromeClient(getBridge());
            getBridge().getWebView().setWebChromeClient(chromeClient);
            getOnBackPressedDispatcher()
                .addCallback(
                    this,
                    new OnBackPressedCallback(true) {
                        @Override
                        public void handleOnBackPressed() {
                            if (chromeClient.exitFullscreen()) return;
                            // Le jeu n'est pas encore à l'écran : rien où revenir
                            if (welcome != null) leaveApp(this);
                            else askGameToGoBack(this);
                        }
                    }
                );
        }
        // Une activité recréée (rotation, retour d'arrière-plan) garde son jeu affiché
        if (savedInstanceState == null && getBridge() != null) {
            showWelcome();
        }
    }

    /**
     * La voix enregistrée de cette appli : la même pour l'activité, qui sert les clips, et pour
     * le plugin (VoicePlugin), qui répond au jeu et se charge avant la fin d'onCreate.
     * @param host hôte du jeu dans l'appli (« localhost »)
     */
    synchronized VoiceClips voice(String host) {
        if (voiceClips == null) voiceClips = new VoiceClips(getApplicationContext(), host);
        return voiceClips;
    }

    /**
     * Répond aux demandes de clips de la voix, avant le serveur de Capacitor qui sert le reste
     * du jeu : celles de la page (client de la WebView) et celles de son service worker, qui
     * intercepte /voice/ et passe par un client à part.
     */
    private void serveVoice(Bridge bridge) {
        final VoiceClips voice = voice(bridge.getHost());
        bridge.setWebViewClient(
            new BridgeWebViewClient(bridge) {
                @Override
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                    WebResourceResponse clip = voice.respond(request.getUrl());
                    return clip != null ? clip : super.shouldInterceptRequest(view, request);
                }
            }
        );
        if (!bridge.getConfig().isResolveServiceWorkerRequests()) return;
        ServiceWorkerController.getInstance()
            .setServiceWorkerClient(
                new ServiceWorkerClient() {
                    @Override
                    public WebResourceResponse shouldInterceptRequest(WebResourceRequest request) {
                        WebResourceResponse clip = voice.respond(request.getUrl());
                        return clip != null ? clip : bridge.getLocalServer().shouldInterceptRequest(request);
                    }
                }
            );
    }

    /** Le comportement habituel du bouton retour : l'appli se ferme */
    private void leaveApp(OnBackPressedCallback callback) {
        callback.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        callback.setEnabled(true);
    }

    /**
     * Demande au jeu de revenir à l'écran précédent. Il répond « true » quand il a reculé ;
     * toute autre réponse, ou pas de réponse à temps, ferme l'appli : le bouton retour ne
     * reste jamais sans effet.
     */
    private void askGameToGoBack(OnBackPressedCallback callback) {
        final WebView webView = getBridge().getWebView();
        final boolean[] settled = { false };
        final Runnable leave = () -> {
            if (settled[0]) return;
            settled[0] = true;
            leaveApp(callback);
        };
        webView.postDelayed(leave, BACK_ANSWER_MS);
        getBridge()
            .eval(
                BACK_SCRIPT,
                answer -> {
                    if (settled[0]) return;
                    if (!"true".equals(answer)) {
                        leave.run();
                        return;
                    }
                    settled[0] = true;
                    webView.removeCallbacks(leave);
                }
            );
    }

    private void showWelcome() {
        welcome = new ImageView(this);
        welcome.setImageResource(R.drawable.bienvenue);
        welcome.setScaleType(ImageView.ScaleType.FIT_CENTER);
        welcome.setBackgroundColor(SPACE_COLOR);
        welcome.setContentDescription(getString(R.string.app_name));
        // Les touchers pendant l'image ne tombent pas sur le jeu caché dessous
        welcome.setClickable(true);
        addContentView(
            welcome,
            new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        );
        shownAt = SystemClock.uptimeMillis();
        getBridge()
            .addWebViewListener(
                new WebViewListener() {
                    @Override
                    public void onPageLoaded(WebView webView) {
                        hideWelcome();
                    }
                }
            );
        welcome.postDelayed(this::hideWelcome, MAX_MS);
    }

    /** Client de Capacitor (permissions, choix de fichiers…) qui accepte le plein écran */
    private final class FullscreenChromeClient extends BridgeWebChromeClient {

        private View fullscreenView;
        private CustomViewCallback fullscreenCallback;

        FullscreenChromeClient(Bridge bridge) {
            super(bridge);
        }

        /**
         * Image d'attente d'une vidéo, avant sa première image. Sans elle, Android pose un grand
         * bouton gris de lecture, que l'enfant voyait à chaque accueil d'un personnage : un point
         * transparent laisse le fond du jeu.
         */
        @Override
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }

        @Override
        public void onShowCustomView(View view, CustomViewCallback callback) {
            if (fullscreenView != null) {
                callback.onCustomViewHidden();
                return;
            }
            fullscreenView = view;
            fullscreenCallback = callback;
            ((ViewGroup) getWindow().getDecorView()).addView(
                    view,
                    new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                );
        }

        @Override
        public void onHideCustomView() {
            if (fullscreenView == null) return;
            ((ViewGroup) getWindow().getDecorView()).removeView(fullscreenView);
            fullscreenView = null;
            CustomViewCallback callback = fullscreenCallback;
            fullscreenCallback = null;
            if (callback != null) callback.onCustomViewHidden();
        }

        /** Quitte le plein écran s'il est en cours ; rend false sinon */
        boolean exitFullscreen() {
            if (fullscreenView == null) return false;
            onHideCustomView();
            return true;
        }
    }

    private void hideWelcome() {
        final ImageView image = welcome;
        if (image == null) return;
        welcome = null;
        long wait = Math.max(0, MIN_MS - (SystemClock.uptimeMillis() - shownAt));
        image.postDelayed(
            () ->
                image
                    .animate()
                    .alpha(0f)
                    .setDuration(FADE_MS)
                    .withEndAction(() -> {
                        ViewGroup parent = (ViewGroup) image.getParent();
                        if (parent != null) parent.removeView(image);
                        image.setImageDrawable(null);
                        image.setVisibility(View.GONE);
                        // Le jeu est à l'écran : l'invite de mise à jour ne couvre plus un chargement
                        updatePrompt.checkAtLaunch();
                    }),
            wait
        );
    }
}
