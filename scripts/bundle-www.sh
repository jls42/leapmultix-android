#!/bin/bash
# Prépare www/ de l'appli Android d'essai : le site de la branche donnée (git archive, sans
# toucher au dossier de travail), sans les sources PNG en haute définition ; puis, depuis le
# dossier de travail (non versionné), les variantes WebP des images de cette branche et leur carte.
# Les fichiers de la liste hors ligne (sw.js) sont ajoutés, sauf les PNG que l'appli ne lit jamais.
# Allègements propres à l'appli, sans perte à l'écran ni à l'oreille : les images d'une fête
# lointaine ne sont pas embarquées (scripts/drop-seasons.mjs, FETES_ABSENTES), la voix
# enregistrée est en Opus, pas en MP3, les vidéos que le jeu ne lit pas sur Android et les PNG
# d'origine remplacés par leurs variantes WebP restent hors de l'appli.
set -euo pipefail
# Le dépôt du jeu, à côté de celui-ci (LEAPMULTIX_REPO pour un autre emplacement)
REPO=${LEAPMULTIX_REPO:-$(cd "$(dirname "$0")/../../leapmultix" && pwd)}
BRANCH=${1:-main}
WWW=$(cd "$(dirname "$0")/.." && pwd)/www
LIST=$(mktemp)
rm -rf "$WWW"
mkdir -p "$WWW"
git -C "$REPO" archive "$BRANCH" index.html parents.html modes.html pwa.html offline.html sw.js \
  manifest.json favicon.ico favicon.png js css img assets \
  | tar -x -C "$WWW" --exclude='assets/voice/*' --exclude='assets/images/*' --exclude='img/*.png'
# Vidéos : sur Android, le jeu essaie la version de 480 px (mobile/), puis celle de 720 px, et
# la grande (960 px) seulement si les deux échouent ; les WebM ne sont proposés que hors mobile
# (buildSourceQueue de js/VideoManager.js). Les WebM et les grandes vidéos ne sont donc pas
# embarqués (44 Mo). Une grande vidéo reste si l'une de ses deux petites versions manque, et la
# construction s'arrête si le jeu ne nomme plus ces deux versions.
VIDEOS="$WWW/assets/videos"
for version in '_mobile.mp4' '_720.mp4'; do
  grep -qF "$version" "$WWW/js/VideoManager.js" || { echo "VideoManager.js ne nomme plus la version $version des vidéos" >&2; exit 1; }
done
find "$VIDEOS" -name '*.webm' -delete
for big in "$VIDEOS"/*.mp4; do
  [[ "$big" == *_720.mp4 ]] && continue
  name=$(basename "$big" .mp4)
  if [[ -s "$VIDEOS/mobile/${name}_mobile.mp4" && -s "$VIDEOS/${name}_720.mp4" ]]; then
    rm "$big"
  else
    echo "grande vidéo gardée (une petite version manque) : $name"
  fi
done
# Images générées : toutes les variantes WebP (pas de perte de qualité) des images que la branche
# a encore, et leur carte. Le dossier de travail garde les variantes d'images retirées du jeu.
# LEAPMULTIX_IMAGES : un autre dossier que celui du jeu, avec sa propre liste d'originaux
# (scripts/fdroid-images.mjs, qui ne refait que les images de l'appli F-Droid).
if [[ -n "${LEAPMULTIX_IMAGES:-}" ]]; then
  cp "$LEAPMULTIX_IMAGES/sources.txt" "$LIST"
else
  git -C "$REPO" ls-tree -r --name-only "$BRANCH" -- assets/images > "$LIST"
fi
python3 -I "$(dirname "$0")/copy-images.py" "${LEAPMULTIX_IMAGES:-$REPO/assets/generated-images}" "$LIST" "$WWW/assets/generated-images"
# Tout ce que la liste hors ligne nomme (pris dans l'arbre de la branche), sauf les PNG d'origine
# dont les variantes WebP sont embarquées et que le code ne nomme pas : le jeu et son service
# worker ne demandent que les variantes (38 Mo de moins ; scripts/unused-pngs.py)
git -C "$REPO" show "$BRANCH:sw.js" | grep -oE "^  '/[^']+'" | tr -d " '" | sed 's#^/##' > "$LIST"
UNUSED=$(mktemp)
python3 -I "$(dirname "$0")/unused-pngs.py" "$WWW" "$LIST" > "$UNUSED"
echo "PNG d'origine non embarqués : $(wc -l < "$UNUSED") ; gardés : $(grep -E '^assets/images/.+\.png$' "$LIST" | grep -cvxFf "$UNUSED" || true)"
while read -r f; do
  [[ -e "$WWW/$f" ]] && continue
  grep -qxF "$f" "$UNUSED" && continue
  mkdir -p "$WWW/$(dirname "$f")"
  if git -C "$REPO" cat-file -e "$BRANCH:$f" 2>/dev/null; then git -C "$REPO" show "$BRANCH:$f" > "$WWW/$f";
  elif [[ -e "$REPO/$f" ]]; then cp "$REPO/$f" "$WWW/$f";
  else echo "absent : $f"; fi
done < "$LIST"
# Un PNG gardé (nommé par le code, ou sans toutes ses variantes) doit être là : le contrôle des
# fêtes (drop-seasons.mjs) laisse passer l'absence d'un PNG dont la carte annonce les variantes
while read -r f; do
  [[ -e "$WWW/$f" ]] || { echo "PNG que l'appli lit, absent du site préparé : $f" >&2; exit 1; }
done < <(grep -E '^assets/images/.+\.png$' "$LIST" | grep -vxFf "$UNUSED" || true)
du -sh "$WWW"; du -sh "$WWW"/* | sort -h | tail -6
grep -m1 "const VERSION" "$WWW/sw.js"

# Pas de mesure d'audience dans l'appli : les blocs de Plausible partent, comme sur un site sans
# domaine (deploy.sh), pré-connexion à plausible.io comprise : aucune connexion au démarrage
sed -i '/<!-- plausible:start -->/,/<!-- plausible:end -->/d' "$WWW/index.html"
if grep -qE "rel=\"(preconnect|dns-prefetch)\" href=\"https://plausible|plausible-init" "$WWW/index.html"; then echo "Plausible encore chargé par index.html" >&2; exit 1; fi
# Le traceur lui-même reste hors de l'appli : ses deux fichiers partent, et leur ligne dans la
# liste hors ligne aussi (un fichier listé mais absent ferait échouer l'installation du service
# worker). Le bouton de refus du site, seul à pouvoir le charger, vit dans la politique du site,
# remplacée plus bas par celle de l'appli.
rm -f "$WWW/js/plausible-init.js" "$WWW/js/vendor/plausible.js"
rmdir --ignore-fail-on-non-empty "$WWW/js/vendor"
sed -i -E "/^  '\/js\/(plausible-init|vendor\/plausible)\.js',$/d" "$WWW/sw.js"
if grep -q "plausible" "$WWW/sw.js" || find "$WWW" -iname '*plausible*' | grep -q .; then echo "Traceur de Plausible encore embarqué" >&2; exit 1; fi

# Aucun paiement hors de Google Play dans l'appli (règle Paiements de Google Play) : la section
# « Soutenir le projet » de l'écran « À propos » (lien PayPal) part ; le site la garde
python3 -I - "$WWW/index.html" <<'PY'
import re, sys
path = sys.argv[1]
page = open(path, encoding="utf-8").read()
section = re.compile(
    r'\s*<div class="about-section">\s*<h2 class="section-title" data-translate="about_support_title">.*?</div>',
    re.S,
)
page, count = section.subn("", page, count=1)
if count != 1 or "paypal" in page.lower():
    sys.exit("Section de soutien (PayPal) introuvable ou encore présente dans index.html")
open(path, "w", encoding="utf-8").write(page)
PY

# Textes du site qui seraient faux dans l'appli (mesure d'audience, première visite en ligne) :
# la politique de confidentialité affichée est celle de l'appli, les mentions légales disent
# qu'elles décrivent le site, deux réponses des questions fréquentes décrivent l'appli
# Les langues ouvertes du jeu qui ont leur voix (scripts/voice-languages.sh) : l'appli embarque
# leur voix, et leurs textes doivent la décrire (contrôle d'app-texts.py)
# (liste lue d'abord dans une variable : un échec du script arrête la construction, ce que la
# lecture directe par mapfile < <(…) laisserait passer)
VOICE_LANGS=()
if [[ "${SANS_VOIX:-}" != 1 ]]; then
  VOICE_LIST=$(bash "$(dirname "$0")/voice-languages.sh" "$REPO" "$BRANCH") || exit 1
  mapfile -t VOICE_LANGS <<< "$VOICE_LIST"
fi
POLICY=$(mktemp)
git -C "$REPO" show "$BRANCH:confidentialite-android.html" > "$POLICY"
# Variante F-Droid (scripts/build-fdroid.sh) : des textes sans Google Play, qui décrivent ses propres
# voix (scripts/fdroid/) ; les badges de Google Play, que plus rien ne montre, partent aussi
FDROID_TEXTS=()
if [[ "${VARIANTE:-play}" = fdroid ]]; then
  [[ "${SANS_VOIX:-}" != 1 ]] || { echo "VARIANTE=fdroid embarque ses voix : sans SANS_VOIX=1" >&2; exit 1; }
  FDROID_TEXTS=(--fdroid)
  VOICE_LANGS=()
  rm -r "$WWW/assets/google-play"
fi
python3 -I "$(dirname "$0")/app-texts.py" "${FDROID_TEXTS[@]}" "$WWW" "$POLICY" "${VOICE_LANGS[@]}"
rm -f "$POLICY"
if grep -qi "plausible analytics" "$WWW/assets/translations/"*.json; then echo "Plausible encore décrit dans les textes de l'appli" >&2; exit 1; fi

# Fêtes : l'appli n'embarque que les images de la fête en cours et de celles qui commencent
# bientôt (dans FETES_PROCHES_JOURS jours au plus, 14 sans elle), environ 70 Mo chacune ;
# FETES_ABSENTES= (vide) les embarque toutes. Le script écrit dans index.html quelles fêtes
# manquent, pour que le jeu ne demande aucune de leurs images, et dit dans le journal avant
# quelle date publier la version suivante.
node "$(dirname "$0")/drop-seasons.mjs" "$WWW"

# Voix enregistrée embarquée (sans réseau) : l'adresse des voix que deploy.sh écrit sur le site,
# puis la voix par défaut de chaque langue, copiée depuis le dépôt des voix (le serveur des voix
# n'est pas joignable depuis l'appli). Ce dépôt est privé : SANS_VOIX=1 construit l'appli sans
# voix enregistrée (un choix dit, jamais deviné : un dépôt introuvable arrête la construction).
# La variante F-Droid n'y touche jamais : ses voix viennent du dépôt public des voix libres.
if [[ "${VARIANTE:-play}" = fdroid ]]; then
  FREE=${LEAPMULTIX_VOIX_LIBRES:-"$REPO/../leapmultix-voix-libres"}
  node "$(dirname "$0")/fdroid-voices.mjs" "$WWW" "$REPO" "$FREE"
  du -sh "$WWW/voice" "$WWW"
  exit 0
fi
VOICES=${LEAPMULTIX_VOICES:-"$REPO/../leapmultix-voices"}
if [[ "${SANS_VOIX:-}" = 1 ]]; then
  echo "SANS_VOIX=1 : aucune voix enregistrée embarquée"
  du -sh "$WWW"
  exit 0
fi
if [[ ! -d "$VOICES/clips" ]]; then
  echo "Dépôt des voix introuvable : $VOICES" >&2
  echo "Il est privé. Pour construire l'appli sans voix enregistrée : SANS_VOIX=1 (DEVELOPPEMENT.md)." >&2
  exit 1
fi
VOICE_META_EMPTY='<meta name="leapmultix-voice-base" content="" />'
VOICE_META='<meta name="leapmultix-voice-base" content="/voice/" />'
grep -qF "$VOICE_META_EMPTY" "$WWW/index.html" || { echo "balise des voix introuvable" >&2; exit 1; }
sed -i "s#$VOICE_META_EMPTY#$VOICE_META#" "$WWW/index.html"
# Les langues lues plus haut (VOICE_LANGS), et elles seules
echo "Voix enregistrée embarquée : ${VOICE_LANGS[*]}"
for lang in "${VOICE_LANGS[@]}"; do
  (cd "$REPO" && npm run -s voice:publish -- local --site "$WWW" --out "$VOICES" --lang "$lang" --audience all --default-on)
done
# Dans l'appli, la voix est en Opus, bien plus léger que le MP3 du site : les clips déjà
# convertis du dépôt des voix (dossier opus/) prennent la place des MP3, et l'index l'annonce.
# --check : rien n'est encodé ici ; un clip absent ou changé arrête la construction (les
# convertir d'abord : node scripts/voice/opus.mjs --out <dépôt des voix> --lang <langue>, dans
# le dépôt du jeu).
for lang in "${VOICE_LANGS[@]}"; do
  (cd "$REPO" && node scripts/voice/opus.mjs --out "$VOICES" --lang "$lang" --check --site "$WWW")
done
# L'index des voix de l'appli annonce exactement ces langues
INDEXED=$(node -e 'const i = JSON.parse(require("fs").readFileSync(process.argv[1], "utf8"));
console.log(Object.keys(i.languages).sort().join(" "))' "$WWW/voice/index.json")
WANTED=$(printf '%s\n' "${VOICE_LANGS[@]}" | sort | paste -sd ' ')
[[ "$INDEXED" = "$WANTED" ]] || { echo "Index des voix : $INDEXED ; attendu : $WANTED" >&2; exit 1; }
# Les liens deviennent des copies : l'APK ne garde pas de lien symbolique
for link in "$WWW"/voice/*/*; do
  [[ -L "$link" ]] || continue
  src=$(readlink -f "$link"); rm "$link"; cp -r "$src" "$link"
done
# Contrôle : plus aucun MP3, et pour chaque langue exactement les clips du manifeste Opus de la
# version que l'index annonce
if find "$WWW/voice" -name '*.mp3' | grep -q .; then
  echo "MP3 encore embarqué dans les voix" >&2
  exit 1
fi
python3 -I "$(dirname "$0")/check-voice-clips.py" "$WWW/voice" "$VOICES/opus"
du -sh "$WWW/voice" "$WWW"
