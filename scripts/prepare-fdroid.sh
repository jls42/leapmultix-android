#!/bin/bash
# Prépare tout ce que Gradle assemble pour l'appli F-Droid : le site du jeu, ses images et ses deux
# voix. F-Droid lance ce même script avant Gradle (metadata/org.jls42.leapmultix.fdroid.yml de
# fdroiddata) : il ne demande ni le SDK d'Android, ni le réseau, ni rien du poste du propriétaire.
#   scripts/prepare-fdroid.sh [branche]
# - Le jeu : le sous-module jeu/, à son commit exact. LEAPMULTIX_REPO=<dépôt du jeu> prend un autre
#   dépôt, à la branche donnée, avec les images qu'il a déjà : pour un essai, pas pour publier.
# - Les images légères sont refaites depuis les originaux du jeu (scripts/fdroid-images.mjs).
# - Les voix : voix-libres/ (scripts/fetch-fdroid-voices.py), ou LEAPMULTIX_VOIX_LIBRES.
# - FETES_SEULES=newyear : d'autres fêtes que celle de FETES ci-dessous.
# Avant : npm ci --ignore-scripts
set -euo pipefail
APP=$(cd "$(dirname "$0")/.." && pwd)
cd "$APP"
export VARIANTE=fdroid
# La fête qui arrive après la sortie de cette version : à changer d'une version à l'autre
FETES=lunarnewyear
export FETES_SEULES=${FETES_SEULES-$FETES}
export LEAPMULTIX_VOIX_LIBRES=${LEAPMULTIX_VOIX_LIBRES:-$APP/voix-libres}
if [[ -z "${LEAPMULTIX_REPO:-}" ]]; then
  export LEAPMULTIX_REPO=$APP/jeu
  [[ -f "$LEAPMULTIX_REPO/sw.js" ]] || { echo "jeu absent : git submodule update --init jeu" >&2; exit 1; }
  BRANCH=HEAD
  echo "=== images du jeu $(date +%H:%M:%S)"
  node scripts/fdroid-images.mjs "$LEAPMULTIX_REPO"
  export LEAPMULTIX_IMAGES=$LEAPMULTIX_REPO/dist/assets/images
else
  BRANCH=${1:-main}
fi
echo "=== site ($BRANCH) $(date +%H:%M:%S)"
bash scripts/bundle-www.sh "$BRANCH" | tail -8
echo "=== cap sync et images $(date +%H:%M:%S)"
node_modules/.bin/cap sync android 2>&1 | tail -3
bash scripts/pack-assets.sh
bash scripts/check-site.sh fdroid

# Le numéro écrit pour F-Droid est celui du jeu embarqué : v140 donne 14000, et une correction de
# l'appli avec le même jeu 14001 (v140.1)
SITE=$(grep -oE "const VERSION = 'v[0-9]+'" www/sw.js | grep -oE '[0-9]+')
CODE=$(sed -n 's/^versionCode=//p' scripts/fdroid/version.txt)
NAME=$(sed -n 's/^versionName=//p' scripts/fdroid/version.txt)
[[ "$CODE" =~ ^[0-9]+$ ]] || { echo "version.txt : versionCode illisible" >&2; exit 1; }
REVISION=$((CODE - SITE * 100))
WANTED="v$SITE"
if ((REVISION > 0)); then WANTED="v$SITE.$REVISION"; fi
if ((REVISION < 0 || REVISION > 99)) || [[ "$NAME" != "$WANTED" ]]; then
  echo "scripts/fdroid/version.txt : $NAME ($CODE), alors que le jeu embarqué est v$SITE" >&2
  exit 1
fi
echo "=== prêt pour Gradle : $NAME ($CODE)"
