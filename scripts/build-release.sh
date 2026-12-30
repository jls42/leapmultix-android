#!/bin/bash
# AAB de publication pour le Play Store : site de la branche donnée, packs, bundlePlayRelease signé
# par la clé d'envoi (propriétés Gradle du propriétaire, que ce script ne lit jamais), puis
# contrôles : numéro de version tiré du site, appli non débogable, signature présente et qui
# n'est pas la clé de débogage, taille de chaque module, contenu (scripts/check-bundle.sh).
# REVISION=1 : seconde publication d'un même site (le Play Store refuse un numéro déjà envoyé).
# Rien n'est installé sur un téléphone : l'appli des testeurs vient du Play Store.
set -euo pipefail
BRANCH=${1:-main}
REVISION=${REVISION:-0}
APP=$(cd "$(dirname "$0")/.." && pwd)
S=${TMPDIR:-/tmp}/leapmultix-android
mkdir -p "$S"
BT=$HOME/Android/bundletool/bundletool-all-1.18.3.jar
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export ANDROID_HOME=$HOME/Android/Sdk
AAB=$APP/android/app/build/outputs/bundle/playRelease/app-play-release.aab
cd "$APP"
# Une appli publiée embarque toujours la voix enregistrée
if [[ "${SANS_VOIX:-}" = 1 ]]; then
  echo "SANS_VOIX=1 refusé : un AAB de publication embarque la voix enregistrée" >&2
  exit 1
fi
echo "=== site ($BRANCH) $(date +%H:%M:%S)"
[[ "${SKIP_SITE:-}" = 1 ]] || bash scripts/bundle-www.sh "$BRANCH" | tail -4
echo "=== cap sync $(date +%H:%M:%S)"
[[ "${SKIP_SITE:-}" = 1 ]] || node_modules/.bin/cap sync android 2>&1 | tail -3
echo "=== packs $(date +%H:%M:%S)"
[[ "${SKIP_SITE:-}" = 1 ]] || bash scripts/pack-assets.sh
bash scripts/check-site.sh play
echo "=== AAB de publication $(date +%H:%M:%S)"
rm -f "$AAB"
if ! (cd android && ./gradlew --no-daemon --quiet -Dorg.gradle.jvmargs=-Xmx4g \
  -PappRevision="$REVISION" bundlePlayRelease) > "$S/release-gradle.log" 2>&1; then
  tail -30 "$S/release-gradle.log" >&2
  echo "Construction en échec (journal : $S/release-gradle.log)" >&2
  exit 1
fi
ls -l "$AAB"

echo "=== contrôles $(date +%H:%M:%S)"
manifest() { # <chemin XPath dans le manifeste de l'AAB>
  local xpath=$1
  "$JAVA_HOME/bin/java" -jar "$BT" dump manifest --bundle="$AAB" --xpath="$xpath"
}
SITE=$(grep -oE "const VERSION = 'v[0-9]+'" www/sw.js | grep -oE '[0-9]+')
EXPECTED=$((SITE * 100 + REVISION))
CODE=$(manifest /manifest/@android:versionCode)
NAME=$(manifest /manifest/@android:versionName)
echo "versionCode $CODE, versionName $NAME (site v$SITE)"
[[ "$CODE" = "$EXPECTED" ]] || { echo "versionCode $CODE, attendu $EXPECTED" >&2; exit 1; }
DEBUGGABLE=$(manifest /manifest/application/@android:debuggable)
[[ -z "$DEBUGGABLE" ]] || [[ "$DEBUGGABLE" = false ]] || { echo "AAB débogable" >&2; exit 1; }
echo "non débogable"
# Taille de chaque module (fichiers décompressés) : base (avec la voix), images_pack
unzip -l "$AAB" | awk 'NF == 4 && $4 ~ "/" { split($4, p, "/"); size[p[1]] += $1 }
  END { for (m in size) if (m != "META-INF" && m != "BUNDLE-METADATA") printf "%-12s %6.1f Mo\n", m, size[m] / 1048576 }' | sort
# Voix enregistrée : rangée par langue dans le module de base (res/raw-<langue>/). Toutes les
# langues y sont, avec tous les clips du site préparé (www/), relus octet pour octet (un site ou
# des ressources repris par SKIP_SITE=1 pourraient venir d'une construction sans voix), et
# aucun clip n'est resté en fichier séparé : l'appli n'embarque que l'Opus rangé
VOICE_LIST=$(bash scripts/voice-languages.sh "${LEAPMULTIX_REPO:-$APP/../leapmultix}" "$BRANCH") || exit 1
mapfile -t VOICE_LANGS <<< "$VOICE_LIST"
for lang in "${VOICE_LANGS[@]}"; do
  [[ -d "www/voice/$lang" ]] || { echo "Voix enregistrée absente du site préparé ($lang)" >&2; exit 1; }
done
python3 -I scripts/check-voice-bundle.py "$AAB" www/voice
# Signature : jarsigner et keytool la lisent sans mot de passe
if "$JAVA_HOME/bin/jarsigner" -verify "$AAB" | grep -q 'jar is unsigned'; then
  echo "AAB NON SIGNÉ, pas prêt pour le Play Store : clé d'envoi absente (DEVELOPPEMENT.md, « Publier »)" >&2
  exit 2
fi
CERT=$("$JAVA_HOME/bin/keytool" -printcert -jarfile "$AAB")
if grep -q 'CN=Android Debug' <<< "$CERT"; then
  echo "AAB signé par la clé de débogage : le Play Store le refuse" >&2
  exit 1
fi
grep -m1 -E 'SHA256:' <<< "$CERT"
# Contenu : le jeu et rien d'autre (ni fichier de travail, ni chemin du poste, ni clé)
bash scripts/check-bundle.sh "$AAB"
echo "=== prêt à envoyer : $AAB"
