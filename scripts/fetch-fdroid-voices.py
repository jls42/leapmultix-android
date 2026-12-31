#!/usr/bin/env python3
"""Télécharge les deux voix libres de l'appli F-Droid (scripts/fdroid/voices.json).

    fetch-fdroid-voices.py <dossier>

Chaque voix est une archive publique de leapmultix-voix-libres, comparée à son empreinte SHA-256
avant d'être ouverte. Seuls les clips et leur liste en sortent (<dossier>/opus/<langue>/…), et
l'archive n'est pas gardée. Une voix déjà là n'est pas téléchargée ; scripts/fdroid-voices.mjs
compare ensuite chaque clip à sa propre empreinte.
"""

import hashlib
import io
import json
import re
import sys
import urllib.request
import zipfile
from pathlib import Path

VOICES = Path(__file__).resolve().parent / "fdroid" / "voices.json"
SOURCE = "https://github.com/jls42/leapmultix-voix-libres/releases/download/"
MEMBER = re.compile(r"^opus/[a-z]{2}/[a-z]+-v\d+-\d+(\.json|/[0-9a-z]+\.ogg)$")


def https_only() -> urllib.request.OpenerDirector:
    """Ouvre des adresses https et rien d'autre, redirections de GitHub comprises : ni fichier du
    poste, ni http, ni ftp."""
    opener = urllib.request.OpenerDirector()
    for handler in (
        urllib.request.HTTPSHandler,
        urllib.request.HTTPRedirectHandler,
        urllib.request.HTTPDefaultErrorHandler,
        urllib.request.HTTPErrorProcessor,
        urllib.request.UnknownHandler,
    ):
        opener.add_handler(handler())
    return opener


def download(url: str, digest: str) -> bytes:
    if not url.startswith(SOURCE):
        sys.exit(f"adresse inattendue : {url}")
    with https_only().open(url, timeout=120) as answer:
        data = answer.read()
    found = hashlib.sha256(data).hexdigest()
    if found != digest:
        sys.exit(f"{url} : empreinte {found}, attendue {digest}")
    return data


def unpack(data: bytes, folder: Path) -> int:
    count = 0
    with zipfile.ZipFile(io.BytesIO(data)) as archive:
        for name in archive.namelist():
            if not MEMBER.match(name):
                continue
            target = folder / name
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_bytes(archive.read(name))
            count += 1
    return count


def main() -> int:
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    folder = Path(sys.argv[1])
    for lang, voice in json.loads(VOICES.read_text(encoding="utf-8"))["languages"].items():
        if (folder / "opus" / lang / f"{voice['version']}.json").is_file():
            print(f"voix {lang} ({voice['version']}) : déjà là")
            continue
        count = unpack(download(voice["archive"], voice["archiveSha256"]), folder)
        print(f"voix {lang} ({voice['version']}) : {count} fichiers")
    return 0


if __name__ == "__main__":
    sys.exit(main())
