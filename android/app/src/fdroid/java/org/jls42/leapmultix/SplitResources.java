package org.jls42.leapmultix;

import android.app.Activity;
import android.content.Context;

/** Variante F-Droid : un seul APK, où tout est déjà. Aucune ressource n'arrive après coup. */
final class SplitResources {

    private SplitResources() {}

    static void attachTo(Activity activity) {
        // Rien à brancher : l'APK contient toutes ses ressources
    }

    static void attachTo(Context context) {
        // Rien à brancher : l'APK contient toutes ses ressources
    }
}
