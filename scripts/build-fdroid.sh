#!/bin/bash
# APK de la variante F-Droid : le site de la branche donnée, toutes les images dans l'APK, aucune
# bibliothèque de Google, et une appli à part (org.jls42.leapmultix.fdroid), qui s'installe à côté
# de celle de Google Play. Deux voix enregistrées, libres (scripts/fdroid/voices.json) : français et
# anglais ; ailleurs, le jeu lit avec la voix de l'appareil. Une liste fixe de fêtes, pour que la
# même version donne la même appli quel que soit le jour de la construction.
#   scripts/build-fdroid.sh [branche]            APK de publication, non signé : F-Droid le signe
#   TYPE=debug scripts/build-fdroid.sh [branche] APK d'essai, signé par la clé de débogage
#   REVISION=1                                   correction de l'appli, avec le même jeu
#   FETES_SEULES=newyear                         d'autres fêtes que celle de FETES ci-dessous
#   SKIP_SITE=1                                  sans refaire www/ ni les images
# Rien n'est installé sur un téléphone.
set -euo pipefail
BRANCH=${1:-main}
TYPE=${TYPE:-release}
REVISION=${REVISION:-0}
# Gradle nomme lui-même « unsigned » un APK sans signature : c'est celui que F-Droid attend
case "$TYPE" in
  release) FILE=app-fdroid-release-unsigned.apk ;;
  debug) FILE=app-fdroid-debug.apk ;;
  *) echo "TYPE : release ou debug, pas « $TYPE »" >&2; exit 1 ;;
esac
APP=$(cd "$(dirname "$0")/.." && pwd)
export JAVA_HOME=${JAVA_HOME:-/usr/lib/jvm/java-21-openjdk-amd64}
export ANDROID_HOME=${ANDROID_HOME:-$HOME/Android/Sdk}
export VARIANTE=fdroid
# La fête qui arrive après la sortie de cette version : à changer d'une version à l'autre
FETES=lunarnewyear
export FETES_SEULES=${FETES_SEULES-$FETES}
cd "$APP"
if [[ "${SKIP_SITE:-}" != 1 ]]; then
  echo "=== site ($BRANCH) $(date +%H:%M:%S)"
  bash scripts/bundle-www.sh "$BRANCH" | tail -8
  echo "=== cap sync et images $(date +%H:%M:%S)"
  node_modules/.bin/cap sync android 2>&1 | tail -3
  bash scripts/pack-assets.sh
fi
bash scripts/check-site.sh fdroid
echo "=== APK F-Droid ($TYPE) $(date +%H:%M:%S)"
APK=$APP/android/app/build/outputs/apk/fdroid/$TYPE/$FILE
rm -f "$APK"
(cd android && ./gradlew --no-daemon --quiet -Dorg.gradle.jvmargs=-Xmx4g \
  -PappRevision="$REVISION" ":app:assembleFdroid${TYPE^}")
ls -l "$APK"

echo "=== contrôles $(date +%H:%M:%S)"
INFO=$(bash scripts/check-fdroid.sh "$APK")
echo "$INFO"
SITE=$(grep -oE "const VERSION = 'v[0-9]+'" www/sw.js | grep -oE '[0-9]+')
grep -qF "versionCode='$((SITE * 100 + REVISION))' versionName='v$SITE" <<< "$INFO" \
  || { echo "version inattendue (site v$SITE, révision $REVISION)" >&2; exit 1; }
T=$(mktemp -d)
trap 'rm -rf "$T"' EXIT
unzip -Z1 "$APK" > "$T/files"
# Toutes les images du jeu sont dans l'APK, et elles seules
grep '^assets/public/assets/generated-images/.*\.webp$' "$T/files" | sed 's#^assets/public/##' | sort > "$T/images"
(cd www && find assets/generated-images -name '*.webp' | sort) > "$T/expected"
[[ -s "$T/images" ]] || { echo "aucune image du jeu dans l'APK" >&2; exit 1; }
diff "$T/expected" "$T/images" >&2 || { echo "images de l'APK différentes de celles du site" >&2; exit 1; }
echo "$(wc -l < "$T/images") images du jeu dans l'APK"
if grep '/google-play/' "$T/files" >&2; then
  echo "badge de Google Play dans l'APK" >&2
  exit 1
fi
# Les voix : celles de scripts/fdroid/voices.json, et elles seules (une voix qui n'est pas libre ne
# doit jamais partir chez F-Droid)
python3 -I scripts/check-fdroid-voices.py "$APK" scripts/fdroid/voices.json www/voice
if [[ "$TYPE" = debug ]]; then
  bash scripts/check-bundle.sh "$APK" --debug
else
  bash scripts/check-bundle.sh "$APK"
fi
echo "=== prêt : $APK"
