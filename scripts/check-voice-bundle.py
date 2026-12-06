#!/usr/bin/env python3
"""Contrôle la voix enregistrée rangée dans un AAB : toutes les langues, tous les clips.

    check-voice-bundle.py <AAB> <www/voice>

Pour chaque langue de l'index du site préparé (www/voice/index.json), le module de base de
l'AAB doit porter res/raw-<langue>/voix_index.json et voix.ogg (scripts/pack-voice.py) : la
même version, exactement les clips du dossier du site, et chaque clip relu dans voix.ogg
identique à l'original, octet pour octet. La ressource sans langue (res/raw/) ne porte aucun
clip : sinon chaque téléphone la recevrait en plus de sa langue.
Code de sortie 0 : tout y est. 1 : un écart, dit sur la sortie d'erreur.
"""

import json
import sys
import zipfile
from pathlib import Path

MIN_CLIPS = 1000


def read(path):
    # Chemins donnés par scripts/build-release.sh sur le poste de construction, jamais par un tiers
    return path.read_bytes()  # NOSONAR


def packed_voice(bundle, lang):
    """L'index et le fichier des clips d'une langue dans l'AAB, ou None quand ils manquent."""
    index_name, packed_name = f"base/res/raw-{lang}/voix_index.json", f"base/res/raw-{lang}/voix.ogg"
    names = set(bundle.namelist())
    if index_name not in names or packed_name not in names:
        return None
    return json.loads(bundle.read(index_name)), bundle.read(packed_name)


def site_clips(site, lang, entry):
    """Le dossier des clips de la version annoncée par le site, et leurs noms."""
    folder = site / lang / entry.get("version", "")
    return folder, ({path.stem for path in folder.glob("*.ogg")} if folder.is_dir() else set())


def reread_gaps(lang, clips, packed, folder):
    """Chaque clip relu dans le fichier de l'AAB doit être celui du site, octet pour octet."""
    wrong = sum(
        packed[offset : offset + length] != read(folder / f"{name}.ogg")
        for name, (offset, length) in clips.items()
    )
    if wrong or len(packed) != sum(length for _, length in clips.values()):
        return [f"voix {lang} : {wrong} clips relus différents de l'original"]
    return []


def language_gaps(bundle, site, lang, entry):
    """Écarts d'une langue : phrases prêtes à afficher, liste vide quand tout y est."""
    voice = packed_voice(bundle, lang)
    if voice is None:
        return [f"voix {lang} : absente de l'AAB (base/res/raw-{lang}/)"]
    index, packed = voice
    folder, expected = site_clips(site, lang, entry)
    clips = index.get("clips", {})
    print(f"voix {lang} ({index.get('version')}) : {len(clips)} clips dans l'AAB, {len(expected)} dans www/")
    if (index.get("lang"), index.get("version")) != (lang, entry.get("version")):
        return [f"voix {lang} : l'AAB porte {index.get('lang')}/{index.get('version')}"]
    if len(expected) < MIN_CLIPS or set(clips) != expected:
        return [f"voix {lang} : {len(expected - set(clips))} clips absents, {len(set(clips) - expected)} en trop"]
    return reread_gaps(lang, clips, packed, folder)


def default_gaps(bundle):
    """La ressource sans langue ne porte aucun clip."""
    try:
        index = json.loads(bundle.read("base/res/raw/voix_index.json"))
        size = bundle.getinfo("base/res/raw/voix.ogg").file_size
    except KeyError:
        return ["voix : ressource sans langue (res/raw/) absente de l'AAB"]
    if index.get("clips") or index.get("lang") or size > 16:
        return [f"voix : la ressource sans langue porte des clips ({size} octets)"]
    return []


def stray_gaps(bundle):
    """Aucun clip n'est resté en fichier séparé dans l'AAB."""
    strays = [name for name in bundle.namelist() if "/voice/" in name and name.endswith((".ogg", ".mp3"))]
    if strays:
        return [f"voix : {len(strays)} clips encore en fichiers séparés dans l'AAB ({strays[0]})"]
    return []


def bundle_gaps(bundle, site, languages):
    """Tous les écarts de l'AAB."""
    by_language = [gap for lang, entry in languages.items() for gap in language_gaps(bundle, site, lang, entry)]
    return default_gaps(bundle) + by_language + stray_gaps(bundle)


def main() -> int:
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    site = Path(sys.argv[2])
    languages = json.loads(read(site / "index.json"))["languages"]
    with zipfile.ZipFile(sys.argv[1]) as bundle:  # NOSONAR
        gaps = bundle_gaps(bundle, site, languages)
    for gap in gaps:
        print(gap, file=sys.stderr)
    return 1 if gaps else 0


if __name__ == "__main__":
    sys.exit(main())
