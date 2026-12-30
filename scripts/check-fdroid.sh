#!/bin/bash
# Contrôle de l'APK F-Droid : la bonne appli, sans accès à Internet, et aucun code propriétaire de
# Google (Google Play, ses services et ses achats, Firebase, ML Kit, publicité). Il lit les classes
# de l'APK et son manifeste. Un simple texte ne compte pas : une bibliothèque libre d'Android
# (androidx.activity) nomme le sélecteur de photos de Google sans en embarquer le code.
#   scripts/check-fdroid.sh <fichier.apk>
set -euo pipefail
APK=${1:?fichier .apk attendu}
[[ -f "$APK" ]] || { echo "introuvable : $APK" >&2; exit 1; }
SDK=${ANDROID_HOME:-$HOME/Android/Sdk}
# L'outil de lecture des APK le plus récent du SDK
AAPT=$(find "$SDK/build-tools" -name aapt2 | sort -V | tail -1)
[[ -n "$AAPT" ]] || { echo "aapt2 introuvable dans $SDK/build-tools" >&2; exit 1; }
T=$(mktemp -d)
trap 'rm -rf "$T"' EXIT

"$AAPT" dump badging "$APK" > "$T/badging"
grep -m1 '^package:' "$T/badging"
grep -qF "package: name='org.jls42.leapmultix.fdroid' " "$T/badging" || { echo "identifiant inattendu" >&2; exit 1; }

unzip -q "$APK" 'classes*.dex' -d "$T"
"$AAPT" dump xmltree --file AndroidManifest.xml "$APK" > "$T/manifest"
# Dans une classe compilée, un type s'écrit « Lcom/google/… »
# (grep rend 1 quand il ne trouve rien, 2 quand il n'a pas pu lire : seul 1 est une bonne nouvelle)
CODE='Lcom/(android/(billingclient|vending|installreferrer)'
CODE+='|google/(android/(play|gms|ump|datatransport|finsky)|firebase|mlkit|ads))/[A-Za-z0-9_/$]*'
export LC_ALL=C
grep -haoE "$CODE" "$T"/classes*.dex > "$T/found" || [[ $? = 1 ]]
grep -E 'com\.(android\.(vending|billingclient)|google\.(android\.(play|gms)|firebase))' "$T/manifest" >> "$T/found" || [[ $? = 1 ]]
if [[ -s "$T/found" ]]; then
  sort -u "$T/found" | head -20 >&2
  echo "REFUSÉ : Google Play dans le code ou le manifeste de l'APK F-Droid" >&2
  exit 1
fi
echo "aucune bibliothèque de Google Play"
# Sans cette autorisation, Android refuse tout accès au réseau, celui de la WebView compris : c'est
# ce que promet la politique de confidentialité de la variante
"$AAPT" dump permissions "$APK" > "$T/permissions"
if grep -F "'android.permission.INTERNET'" "$T/permissions" >&2; then
  echo "REFUSÉ : l'APK F-Droid demande l'accès à Internet" >&2
  exit 1
fi
echo "aucun accès au réseau"
