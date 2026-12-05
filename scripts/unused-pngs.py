#!/usr/bin/env python3
"""PNG d'origine que l'appli n'a pas à embarquer.

Le jeu et son service worker demandent les variantes WebP d'une image dès que la carte
(assets/generated-images/image-map.json) les annonce : le PNG d'origine n'est alors jamais lu.
Ce script lit la liste hors ligne (un chemin par ligne) et écrit, sur la sortie standard, les
PNG de assets/images/ à ne pas copier. Un PNG reste embarqué dans deux cas : une de ses
variantes manque dans le site préparé, ou le code le nomme en toutes lettres (il est alors lu
tel quel, comme le mur de MultiMiam ou la tête d'avatar de repli).

Usage : unused-pngs.py <www> <liste hors ligne>
"""

import json
import re
import sys
from pathlib import Path

ORIGINAL = re.compile(r"^assets/images/(.+)\.png$")
NAMED = re.compile(r"assets/images/[A-Za-z0-9_./-]+\.png")
CODE_TYPES = {".js", ".css", ".html", ".json"}


def named_in_code(www: Path) -> set[str]:
    """Les PNG que le code du jeu nomme en entier (la liste hors ligne de sw.js ne compte pas)."""
    named: set[str] = set()
    for path in www.rglob("*"):
        if path.suffix not in CODE_TYPES or path.name == "sw.js" or not path.is_file():
            continue
        named.update(NAMED.findall(path.read_text(encoding="utf-8", errors="ignore")))
    return named


def main() -> None:
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    www, listing = Path(sys.argv[1]), Path(sys.argv[2])
    generated = www / "assets/generated-images"
    variants = json.loads((generated / "image-map.json").read_text(encoding="utf-8"))
    named = named_in_code(www)
    for line in listing.read_text(encoding="utf-8").splitlines():
        match = ORIGINAL.match(line)
        if not match or line in named:
            continue
        files = (variants.get(match.group(1)) or {}).get("resolutions") or {}
        if files and all((generated / name).is_file() for name in files.values()):
            print(line)


if __name__ == "__main__":
    main()
