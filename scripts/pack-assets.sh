#!/bin/bash
# Après `cap sync android` (scripts/build-aab.sh) : déplace les images du site copié dans l'appli
# vers leur pack de ressources (Play Asset Delivery, install-time), au même chemin sous public/,
# et range la voix de chaque langue dans une ressource de cette langue (res/raw-<langue>/,
# scripts/pack-voice.py) : Google Play ne livre à un téléphone que la voix de ses langues.
# Le module de base garde le reste (pages, code, sons, polices). Puis : ./gradlew bundlePlayRelease.
# La variante F-Droid (scripts/build-fdroid.sh) prend les mêmes dossiers : son APK lit le pack
# d'images comme un dossier de ressources ordinaire (sourceSets d'app/build.gradle).
# SANS_VOIX=1 : pas de voix enregistrée (scripts/bundle-www.sh), aucune ressource de voix par langue.
set -euo pipefail
ANDROID=$(cd "$(dirname "$0")/../android" && pwd)
PUBLIC="$ANDROID/app/src/main/assets/public"
move() { # <pack> <chemin sous public/>
  local pack=$1 item=$2
  local dest="$ANDROID/$pack/src/main/assets/public/$item"
  [[ -e "$PUBLIC/$item" ]] || { echo "absent : $item" >&2; exit 1; }
  rm -rf "$dest"
  mkdir -p "$(dirname "$dest")"
  mv "$PUBLIC/$item" "$dest"
}
RES="$ANDROID/app/src/main/res"
rm -rf "$ANDROID/images_pack/src"
# Les voix d'une construction précédente (res/raw-<langue>/) ; res/raw/, suivi par git, reste
find "$RES" -mindepth 1 -maxdepth 1 -type d -name 'raw-*' -exec rm -rf {} +
move images_pack assets/generated-images
move images_pack img
if [[ "${SANS_VOIX:-}" = 1 ]]; then
  # Appli construite sans voix enregistrée : seule la ressource sans langue (res/raw/), vide
  [[ ! -e "$PUBLIC/voice" ]] || { echo "SANS_VOIX=1, mais le site embarque des voix" >&2; exit 1; }
else
  [[ -s "$PUBLIC/voice/index.json" ]] || { echo "absent : voice/index.json" >&2; exit 1; }
  python3 -I "$(dirname "$0")/pack-voice.py" "$PUBLIC/voice" "$RES"
  # Les clips sont rangés : le site copié ne garde que l'index, que le jeu lit pour savoir
  # quelles voix existent (l'appli sert chaque clip depuis sa ressource : VoiceClips.java)
  find "$PUBLIC/voice" -mindepth 1 -maxdepth 1 -type d -exec rm -rf {} +
fi
du -sh "$PUBLIC" "$ANDROID/images_pack/src" "$RES"
