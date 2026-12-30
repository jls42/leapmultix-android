package org.jls42.leapmultix;

import android.app.Activity;
import android.content.Context;
import com.google.android.play.core.splitcompat.SplitCompat;

/**
 * Les ressources que Google Play livre après l'installation (la voix d'une langue, téléchargée
 * par VoiceLanguages) : sans ce branchement, l'appli déjà lancée ne les voit pas.
 */
final class SplitResources {

    private SplitResources() {}

    static void attachTo(Activity activity) {
        SplitCompat.installActivity(activity);
    }

    static void attachTo(Context context) {
        SplitCompat.install(context);
    }
}
