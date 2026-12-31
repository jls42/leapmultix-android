#!/usr/bin/env python3
"""Contrôle les voix enregistrées d'un APK F-Droid : celles de voices.json, et rien d'autre.

    check-fdroid-voices.py <fichier.apk>

Il compare l'APK à scripts/fdroid/voices.json et au site préparé (www/voice/) de ce dépôt.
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

ROOT = Path(__file__).resolve().parent.parent
VOICES = ROOT / "scripts" / "fdroid" / "voices.json"
SITE = ROOT / "www" / "voice"
VOICE_FOLDER = "assets/public/voice/"
# res/raw/voix.ogg, suivi par git : ce que lit une langue sans voix enregistrée
NO_VOICE = b"\0"


def packed(folder):
    """Empreinte des clips d'un dossier, mis bout à bout comme le fait pack-voice.py."""
    digest = hashlib.sha256()
    for clip in sorted(folder.iterdir()):
        digest.update(clip.read_bytes())
    return digest.hexdigest()


def expected_sounds(wanted):
    """Empreinte de chaque ressource attendue, et ce qu'elle est."""
    sounds = {packed(SITE / lang / version): f"{lang} ({version})" for lang, version in wanted.items()}
    sounds[hashlib.sha256(NO_VOICE).hexdigest()] = "sans langue (aucun clip)"
    return sounds


def versions(index):
    """La version de chaque langue, dans voices.json comme dans l'index que lit le jeu."""
    return {lang: voice["version"] for lang, voice in index["languages"].items()}


def gaps(archive, wanted, expected):
    """Écarts entre l'APK et ce qui est attendu : phrases prêtes à afficher."""
    names = archive.namelist()
    found = [hashlib.sha256(archive.read(name)).hexdigest() for name in names if name.endswith(".ogg")]
    if sorted(found) != sorted(expected):
        yield f"{len(found)} ressources de voix, attendu : {', '.join(expected.values())}"
    announced = versions(json.loads(archive.read(f"{VOICE_FOLDER}index.json")))
    if announced != wanted:
        yield f"l'index annonce {announced}, attendu {wanted}"
    loose = [name for name in names if name.startswith(VOICE_FOLDER)]
    if loose != [f"{VOICE_FOLDER}index.json"]:
        yield f"clips hors de leur ressource : {loose[:3]}"


def main() -> int:
    wanted = versions(json.loads(VOICES.read_text(encoding="utf-8")))
    expected = expected_sounds(wanted)
    with zipfile.ZipFile(sys.argv[1]) as archive:
        problems = list(gaps(archive, wanted, expected))
    for problem in problems:
        print(f"voix de l'APK F-Droid : {problem}", file=sys.stderr)
    if not problems:
        print(f"voix de l'APK : {', '.join(sorted(expected.values()))}, et aucune autre")
    return 1 if problems else 0


if __name__ == "__main__":
    sys.exit(main())
