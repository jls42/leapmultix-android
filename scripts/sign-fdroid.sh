#!/bin/bash
# Signe l'APK F-Droid que build-fdroid.sh vient de construire. À lancer par le propriétaire, dans son
# terminal : le mot de passe de sa clé lui est demandé par apksigner, et n'est ni affiché ni gardé.
#   scripts/sign-fdroid.sh <clé .jks> [dossier de sortie]
# --alignment-preserved : sans cela, apksigner 35 et plus déplace les fichiers dans l'APK, et F-Droid
# ne peut plus vérifier que son APK est identique au nôtre (essayé avec son outil : refusé sans,
# accepté avec).
set -euo pipefail
KEY=${1:?attendu : <clé .jks> [dossier de sortie]}
APP=$(cd "$(dirname "$0")/.." && pwd)
OUT=${2:-$APP}
export JAVA_HOME=${JAVA_HOME:-/usr/lib/jvm/java-21-openjdk-amd64}
SDK=${ANDROID_HOME:-$HOME/Android/Sdk}
SIGNER=$(find "$SDK/build-tools" -maxdepth 2 -name apksigner | sort -V | tail -1)
[[ -n "$SIGNER" ]] || { echo "apksigner introuvable dans $SDK" >&2; exit 1; }
APK=$APP/android/app/build/outputs/apk/fdroid/release/app-fdroid-release-unsigned.apk
[[ -f "$APK" ]] || { echo "APK absent : scripts/build-fdroid.sh d'abord" >&2; exit 1; }
NAME=$(sed -n 's/^versionName=//p' "$APP/scripts/fdroid/version.txt")
SIGNED=$OUT/leapmultix-fdroid-$NAME.apk
"$SIGNER" sign --ks "$KEY" --alignment-preserved true --out "$SIGNED" "$APK"
rm -f "$SIGNED.idsig"
"$SIGNER" verify --print-certs "$SIGNED" | grep 'certificate SHA-256'
echo "=== signé : $SIGNED"
