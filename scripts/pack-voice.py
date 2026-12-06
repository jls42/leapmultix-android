#!/usr/bin/env python3
"""Range la voix enregistrée de chaque langue dans une ressource Android de cette langue.

    pack-voice.py <dossier voice du site copié> <dossier res de l'appli>

Google Play ne livre à un téléphone que les ressources de ses langues : rangée par langue, la
voix n'y pèse qu'une fois (environ 70 Mo) au lieu de trois. Pour chaque langue de l'index du
site (voice/index.json), le script écrit dans res/raw-<langue>/ :

- voix.ogg : les clips de la version annoncée, mis bout à bout tels quels ;
- voix_index.json : la langue, la version, et pour chaque clip sa place et sa longueur.

res/raw/ (sans langue), suivi par git, porte les mêmes deux fichiers sans aucun clip : c'est
ce que lit un téléphone qui n'a pas reçu la langue demandée, et une appli construite sans voix.
Chaque clip est relu dans le fichier écrit et comparé à l'original : un écart arrête tout.
"""

import json
import re
import sys
from pathlib import Path

CLIP_NAME = re.compile(r"^[0-9a-z]+$")
LANGUAGE = re.compile(r"^[a-z]{2}$")


def read(path):
    # Chemins donnés par scripts/pack-assets.sh sur le poste de construction, jamais par un tiers
    return path.read_bytes()  # NOSONAR


def pack(folder, out):
    """Écrit voix.ogg dans out et rend la place de chaque clip : {nom: [début, longueur]}."""
    clips, offset = {}, 0
    files = sorted(folder.iterdir())
    strays = [path.name for path in files if path.suffix != ".ogg" or not CLIP_NAME.match(path.stem)]
    if strays:
        sys.exit(f"pack-voice : fichiers qui ne sont pas des clips dans {folder} : {strays[:5]}")
    with open(out / "voix.ogg", "wb") as packed:  # NOSONAR
        for path in files:
            data = read(path)
            packed.write(data)
            clips[path.stem] = [offset, len(data)]
            offset += len(data)
    return clips


def check(folder, out, clips):
    """Relit chaque clip dans voix.ogg : il doit être celui du site, octet pour octet."""
    packed = read(out / "voix.ogg")
    wrong = [
        name
        for name, (offset, length) in clips.items()
        if packed[offset : offset + length] != read(folder / f"{name}.ogg")
    ]
    if wrong or len(packed) != sum(length for _, length in clips.values()):
        sys.exit(f"pack-voice : {len(wrong)} clips relus différents de l'original dans {out}")


def main():
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    voice, res = Path(sys.argv[1]), Path(sys.argv[2])
    languages = json.loads(read(voice / "index.json"))["languages"]
    for lang, entry in languages.items():
        version = entry.get("version", "")
        if not LANGUAGE.match(lang) or entry.get("format") != "opus" or not version:
            sys.exit(f"pack-voice : la voix {lang} n'est pas annoncée en Opus par l'index du site")
        folder, out = voice / lang / version, res / f"raw-{lang}"
        out.mkdir(parents=True, exist_ok=True)
        clips = pack(folder, out)
        check(folder, out, clips)
        index = {"lang": lang, "version": version, "clips": clips}
        (out / "voix_index.json").write_text(json.dumps(index, separators=(",", ":")), encoding="utf-8")
        size = (out / "voix.ogg").stat().st_size / 1e6
        print(f"voix {lang} ({version}) : {len(clips)} clips rangés, {size:.1f} Mo")


if __name__ == "__main__":
    main()
