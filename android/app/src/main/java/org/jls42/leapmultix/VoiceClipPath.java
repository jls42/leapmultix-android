package org.jls42.leapmultix;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Adresse d'un clip de la voix enregistrée, telle que le jeu la demande :
 * /voice/&lt;langue&gt;/&lt;version&gt;/&lt;clip&gt;.ogg (le même motif que le service worker du jeu).
 */
final class VoiceClipPath {

    private static final Pattern CLIP = Pattern.compile("^/voice/([a-z]{2})/([a-z0-9][a-z0-9.-]*)/([0-9a-z]+)\\.ogg$");

    final String lang;
    final String version;
    final String clip;

    private VoiceClipPath(String lang, String version, String clip) {
        this.lang = lang;
        this.version = version;
        this.clip = clip;
    }

    /** Le clip que désigne ce chemin, ou null quand ce n'est pas l'adresse d'un clip */
    static VoiceClipPath parse(String path) {
        if (path == null) return null;
        Matcher match = CLIP.matcher(path);
        return match.matches() ? new VoiceClipPath(match.group(1), match.group(2), match.group(3)) : null;
    }
}
