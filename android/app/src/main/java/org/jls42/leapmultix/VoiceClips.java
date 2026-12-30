package org.jls42.leapmultix;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.LocaleList;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Sert au jeu les clips de la voix enregistrée, rangés par langue dans les ressources de
 * l'appli (res/raw-&lt;langue&gt;/voix.ogg : les clips bout à bout ; voix_index.json : la place de
 * chacun ; scripts/pack-voice.py). Google Play ne livre à un téléphone que les ressources de
 * ses langues : la voix n'y pèse qu'une fois.
 *
 * Le jeu demande /voice/&lt;langue&gt;/&lt;version&gt;/&lt;clip&gt;.ogg ; la langue est celle du jeu, pas
 * forcément celle du téléphone, d'où des ressources lues pour cette langue-là. Quand le
 * téléphone ne l'a pas reçue, Android rend la ressource sans langue (res/raw/, aucun clip) :
 * c'est le champ « lang » de l'index lu qui dit si la voix est là, jamais le fait d'avoir
 * trouvé une ressource. Un clip absent répond 404.
 *
 * L'index des voix (/voice/index.json) est servi d'ici aussi : celui du site embarqué, réduit
 * aux langues que le téléphone a vraiment. Pour une langue qui manque, le jeu n'a alors pas de
 * voix enregistrée (il n'en demande aucun clip) ; il la propose au joueur, qui la fait
 * télécharger par Google Play (VoicePlugin, VoiceLanguages).
 */
final class VoiceClips {

    private static final String TAG = "LeapMultixVoix";
    private static final String CLIP_TYPE = "audio/ogg";
    private static final String INDEX_PATH = "/voice/index.json";
    private static final String INDEX_ASSET = "public/voice/index.json";

    /** La voix d'une langue telle que le téléphone l'a reçue : sa version et la place des clips */
    private static final class Voice {

        final Resources resources;
        final String version;
        final Map<String, long[]> places;

        Voice(Resources resources, String version, Map<String, long[]> places) {
            this.resources = resources;
            this.version = version;
            this.places = places;
        }
    }

    private final Context app;
    private final String host;
    private final Map<String, Voice> voices = new HashMap<>();
    private final VoiceDownloads languages;

    /**
     * @param app contexte de l'application
     * @param host hôte du jeu dans l'appli (« localhost ») : rien n'est servi pour un autre
     */
    VoiceClips(Context app, String host) {
        this.app = app;
        this.host = host;
        this.languages = new VoiceLanguages(app);
    }

    VoiceDownloads languages() {
        return languages;
    }

    /** Une langue vient d'arriver : la prochaine demande relit ce que le téléphone a */
    synchronized void forget() {
        voices.clear();
    }

    /** Le téléphone a-t-il la voix de cette langue ? */
    boolean has(String lang) {
        return voiceOf(lang) != null;
    }

    /** L'appli annonce-t-elle une voix pour cette langue (là ou à télécharger) ? */
    boolean offers(String lang) {
        JSONObject index = siteIndex();
        JSONObject entries = index == null ? null : index.optJSONObject("languages");
        return entries != null && entries.has(lang);
    }

    /**
     * La réponse à une requête de la page ou de son service worker : le clip, un 404 quand
     * l'appli n'a pas ce clip, ou null quand l'adresse n'est pas celle d'un clip (la requête
     * suit alors son chemin habituel).
     */
    WebResourceResponse respond(Uri url) {
        if (url == null || !host.equals(url.getHost())) return null;
        if (INDEX_PATH.equals(url.getPath())) return index();
        VoiceClipPath path = VoiceClipPath.parse(url.getPath());
        if (path == null) return null;
        byte[] clip = read(path);
        return clip == null ? notFound() : found(clip);
    }

    private byte[] read(VoiceClipPath path) {
        Voice voice = voiceOf(path.lang);
        if (voice == null || !voice.version.equals(path.version)) return null;
        long[] place = voice.places.get(path.clip);
        if (place == null) return null;
        try (
            AssetFileDescriptor file = voice.resources.openRawResourceFd(R.raw.voix);
            InputStream in = file.createInputStream()
        ) {
            return slice(in, place[0], (int) place[1]);
        } catch (IOException | Resources.NotFoundException error) {
            Log.w(TAG, "clip illisible : " + path.lang + "/" + path.clip, error);
            return null;
        }
    }

    /** L'index des voix du site embarqué, ou null dans une appli construite sans voix */
    private JSONObject siteIndex() {
        try (InputStream in = app.getAssets().open(INDEX_ASSET)) {
            return new JSONObject(readText(in));
        } catch (IOException | JSONException error) {
            return null;
        }
    }

    /**
     * L'index que lit le jeu : celui du site, sans les langues que le téléphone n'a pas (ou pas
     * dans la version annoncée). Null sans index : la requête suit son chemin habituel.
     */
    private WebResourceResponse index() {
        JSONObject index = siteIndex();
        JSONObject entries = index == null ? null : index.optJSONObject("languages");
        if (entries == null) return null;
        try {
            index.put("languages", available(entries));
        } catch (JSONException error) {
            return null;
        }
        byte[] body = index.toString().getBytes(StandardCharsets.UTF_8);
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Length", String.valueOf(body.length));
        headers.put("Cache-Control", "no-cache");
        return new WebResourceResponse("application/json", "utf-8", 200, "OK", headers, new ByteArrayInputStream(body));
    }

    private JSONObject available(JSONObject entries) throws JSONException {
        JSONObject kept = new JSONObject();
        for (Iterator<String> names = entries.keys(); names.hasNext();) {
            String lang = names.next();
            JSONObject entry = entries.optJSONObject(lang);
            Voice voice = voiceOf(lang);
            if (entry != null && voice != null && voice.version.equals(entry.optString("version"))) kept.put(lang, entry);
        }
        return kept;
    }

    /** Les « length » octets qui suivent les « offset » premiers, ou une erreur s'il en manque */
    static byte[] slice(InputStream in, long offset, int length) throws IOException {
        long skipped = 0;
        while (skipped < offset) {
            long step = in.skip(offset - skipped);
            if (step <= 0) throw new IOException("fichier de voix trop court");
            skipped += step;
        }
        byte[] bytes = new byte[length];
        int filled = 0;
        while (filled < length) {
            int step = in.read(bytes, filled, length - filled);
            if (step < 0) throw new IOException("fichier de voix trop court");
            filled += step;
        }
        return bytes;
    }

    /** La voix de cette langue, lue une fois ; null tant que le téléphone ne l'a pas */
    // AppBundleLocaleChanges ne vaut que pour un AAB découpé par langue : la variante de Google Play
    // télécharge les langues absentes (VoiceLanguages), celle de F-Droid est un APK entier
    @SuppressLint("AppBundleLocaleChanges")
    private synchronized Voice voiceOf(String lang) {
        Voice known = voices.get(lang);
        if (known != null) return known;
        Configuration config = new Configuration(app.getResources().getConfiguration());
        config.setLocales(new LocaleList(Locale.forLanguageTag(lang)));
        Context localized = app.createConfigurationContext(config);
        // Une langue arrivée depuis le lancement n'est visible qu'après ce branchement
        SplitResources.attachTo(localized);
        Resources resources = localized.getResources();
        try (InputStream in = resources.openRawResource(R.raw.voix_index)) {
            Voice voice = parseIndex(resources, lang, readText(in));
            if (voice != null) voices.put(lang, voice);
            return voice;
        } catch (IOException | JSONException | Resources.NotFoundException error) {
            Log.w(TAG, "index de la voix illisible : " + lang, error);
            return null;
        }
    }

    /** L'index d'une langue ; null quand c'est celui d'une autre (la ressource sans langue) */
    private static Voice parseIndex(Resources resources, String lang, String text) throws JSONException {
        JSONObject index = new JSONObject(text);
        if (!lang.equals(index.optString("lang"))) return null;
        JSONObject clips = index.getJSONObject("clips");
        Map<String, long[]> places = new HashMap<>(clips.length() * 2);
        for (Iterator<String> names = clips.keys(); names.hasNext();) {
            String name = names.next();
            JSONArray place = clips.getJSONArray(name);
            places.put(name, new long[] { place.getLong(0), place.getLong(1) });
        }
        return new Voice(resources, index.getString("version"), places);
    }

    private static String readText(InputStream in) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[65536];
        for (int read = in.read(buffer); read >= 0; read = in.read(buffer)) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

    private static WebResourceResponse found(byte[] clip) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Length", String.valueOf(clip.length));
        headers.put("Cache-Control", "no-cache");
        return new WebResourceResponse(CLIP_TYPE, null, 200, "OK", headers, new ByteArrayInputStream(clip));
    }

    private static WebResourceResponse notFound() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Cache-Control", "no-store");
        return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", headers, new ByteArrayInputStream(new byte[0]));
    }
}
