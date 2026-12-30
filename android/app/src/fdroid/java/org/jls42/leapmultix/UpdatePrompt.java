package org.jls42.leapmultix;

import androidx.activity.ComponentActivity;

/** Variante F-Droid : l'appli F-Droid propose elle-même les mises à jour, le jeu ne demande rien. */
final class UpdatePrompt {

    UpdatePrompt(ComponentActivity activity) {
        // Rien à préparer : aucune boutique à interroger
    }

    void checkAtLaunch() {
        // Les mises à jour sont annoncées par F-Droid
    }

    void resumeIfStalled() {
        // Aucune mise à jour ne passe par le jeu : aucune à reprendre
    }
}
