#!/usr/bin/env python3
"""Contrôle les voix enregistrées d'un APK F-Droid : celles de voices.json, et rien d'autre.

    check-fdroid-voices.py <fichier.apk> <scripts/fdroid/voices.json> <www/voice>

Les clips d'une langue sont mis bout à bout dans une ressource (pack-voice.py) : l'APK doit avoir une
ressource par langue de voices.json, plus celle sans langue (res/raw/), qui n'a aucun clip : un seul
octet nul. Chaque ressource doit être, octet pour octet, la suite des clips du site préparé, dans
l'ordre de leurs noms. L'index que lit le jeu ne doit nommer que ces voix.
Code de sortie 0 : tout y est. 1 : un écart, dit sur la sortie d'erreur.
"""

import hashlib
import json
import sys
import zipfile
from pathlib import Path

# res/raw/voix.ogg, suivi par git : ce que lit une langue sans voix enregistrée
NO_VOICE = b"\0"


def packed(folder):
    """Empreinte des clips d'un dossier, mis bout à bout comme le fait pack-voice.py."""
    digest = hashlib.sha256()
    for clip in sorted(folder.iterdir()):
        digest.update(clip.read_bytes())  # NOSONAR : dossier du poste de construction
    return digest.hexdigest()


def main() -> int:
    apk, voices, site = sys.argv[1], Path(sys.argv[2]), Path(sys.argv[3])
    wanted = {lang: voice["version"]
              for lang, voice in json.loads(voices.read_text(encoding="utf-8"))["languages"].items()}
    expected = {packed(site / lang / version): f"{lang} ({version})" for lang, version in wanted.items()}
    expected[hashlib.sha256(NO_VOICE).hexdigest()] = "sans langue (aucun clip)"
    with zipfile.ZipFile(apk) as archive:
        sounds = [info for info in archive.infolist() if info.filename.endswith(".ogg")]
        found = [hashlib.sha256(archive.read(info)).hexdigest() for info in sounds]
        index = json.loads(archive.read("assets/public/voice/index.json"))
        loose = [name for name in archive.namelist()
                 if name.startswith("assets/public/voice/") and not name.endswith("/index.json")]
    announced = {lang: voice["version"] for lang, voice in index["languages"].items()}
    problems = []
    if sorted(found) != sorted(expected):
        problems.append(f"{len(found)} ressources de voix, attendu : {', '.join(expected.values())}")
    if announced != wanted:
        problems.append(f"l'index annonce {announced}, attendu {wanted}")
    if loose:
        problems.append(f"clips hors de leur ressource : {loose[:3]}")
    for problem in problems:
        print(f"voix de l'APK F-Droid : {problem}", file=sys.stderr)
    if not problems:
        size = sum(info.file_size for info in sounds) / 2**20
        print(f"voix de l'APK : {', '.join(sorted(expected.values()))}, {size:.0f} Mo, et aucune autre")
    return 1 if problems else 0


if __name__ == "__main__":
    sys.exit(main())
