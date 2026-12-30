#!/bin/bash
# Le site déjà copié dans l'appli est-il celui de cette variante ? Les deux partagent les mêmes
# dossiers : avec SKIP_SITE=1, l'une prendrait sinon les textes, les voix et les images de l'autre.
# Le site de Google Play garde les liens (masqués) vers sa fiche ; celui de F-Droid n'en a aucun.
#   scripts/check-site.sh <play|fdroid>
set -euo pipefail
WANTED=${1:?variante attendue : play ou fdroid}
PAGE=$(cd "$(dirname "$0")/.." && pwd)/android/app/src/main/assets/public/index.html
[[ -f "$PAGE" ]] || { echo "aucun site dans l'appli : relancer sans SKIP_SITE=1" >&2; exit 1; }
FOUND=fdroid
if grep -q 'data-android-app-link' "$PAGE"; then FOUND=play; fi
[[ "$FOUND" = "$WANTED" ]] || { echo "site préparé pour la variante $FOUND, pas $WANTED : relancer sans SKIP_SITE=1" >&2; exit 1; }
