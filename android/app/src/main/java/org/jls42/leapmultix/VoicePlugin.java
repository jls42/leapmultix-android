package org.jls42.leapmultix;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * La voix enregistrée d'une langue, vue du jeu. L'appli ne reçoit à l'installation que la voix
 * des langues du téléphone ; le jeu demande ici si celle de sa langue est là, et la fait
 * télécharger par Google Play quand le joueur l'accepte.
 *
 * status({ lang }) répond { lang, state, percent } : state vaut « installed » (la voix est
 * là), « downloading » (percent de 0 à 100), « missing » (l'appli la propose, elle n'est pas
 * là) ou « none » (aucune voix enregistrée pour cette langue dans cette appli).
 * download({ lang }) lance le téléchargement et répond comme status. Chaque changement est
 * ensuite envoyé par l'événement « voiceLanguage » : { lang, state, percent, error }, où state
 * peut aussi valoir « failed » (error : le code de Google Play).
 */
@CapacitorPlugin(name = "LeapMultixVoice")
public class VoicePlugin extends Plugin {

    private static final String EVENT = "voiceLanguage";
    private static final String MISSING = "missing";
    private static final String NONE = "none";

    private VoiceClips voice;

    @Override
    public void load() {
        voice = ((MainActivity) getActivity()).voice(getBridge().getHost());
        voice.languages().attach(getActivity());
        voice
            .languages()
            .listen((lang, state, percent, errorCode) -> {
                if (VoiceLanguages.INSTALLED.equals(state)) voice.forget();
                JSObject change = answer(lang, state, percent);
                change.put("error", errorCode);
                notifyListeners(EVENT, change);
            });
    }

    @PluginMethod
    public void status(PluginCall call) {
        String lang = languageOf(call);
        if (lang != null) call.resolve(answer(lang, stateOf(lang), Math.max(0, voice.languages().percentOf(lang))));
    }

    @PluginMethod
    public void download(PluginCall call) {
        String lang = languageOf(call);
        if (lang == null) return;
        if (!voice.offers(lang)) {
            call.reject("aucune voix enregistrée pour cette langue");
            return;
        }
        voice.languages().download(lang, voice.has(lang));
        call.resolve(answer(lang, stateOf(lang), Math.max(0, voice.languages().percentOf(lang))));
    }

    /** La langue demandée (deux lettres), ou null après avoir refusé l'appel */
    private String languageOf(PluginCall call) {
        String lang = call.getString("lang");
        if (lang == null || !lang.matches("[a-z]{2}")) {
            call.reject("lang attendu (deux lettres)");
            return null;
        }
        return lang;
    }

    private String stateOf(String lang) {
        if (voice.has(lang)) return VoiceLanguages.INSTALLED;
        if (voice.languages().percentOf(lang) >= 0) return VoiceLanguages.DOWNLOADING;
        return voice.offers(lang) ? MISSING : NONE;
    }

    private static JSObject answer(String lang, String state, int percent) {
        JSObject answer = new JSObject();
        answer.put("lang", lang);
        answer.put("state", state);
        answer.put("percent", percent);
        return answer;
    }
}
