#!/bin/bash
# Langues dont l'appli embarque la voix enregistrée : celles que le jeu de la branche donnée
# ouvre et pour lesquelles il a une voix (js/core/languages.js : open et recorded). Une langue
# encore fermée n'embarque pas sa voix, même enregistrée.
#   scripts/voice-languages.sh <dépôt du jeu> <branche>   → un code de langue par ligne
set -euo pipefail
REPO=$1
BRANCH=$2
LANGS=$({
  git -C "$REPO" show "$BRANCH:js/core/languages.js"
  echo 'for (const l of LANGUAGES) if (l.open && l.recorded) console.log(l.code);'
} | node --input-type=module)
[[ -n "$LANGS" ]] || { echo "Aucune langue ouverte avec une voix enregistrée ($BRANCH)" >&2; exit 1; }
# Un code refusé se dit sur la sortie d'erreur : la sortie ne porte que la liste
if BAD=$(grep -vxE '[a-z]{2}' <<< "$LANGS"); then
  echo "Code de langue inattendu ($BRANCH) : $BAD" >&2
  exit 1
fi
echo "$LANGS"
