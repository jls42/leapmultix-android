#!/usr/bin/env python3
"""Copie dans l'appli les variantes WebP des images que le site embarqué a encore.

Le dossier des images générées du jeu (non versionné) garde les variantes d'images retirées
depuis : elles n'entrent pas dans l'appli. La carte des images est réécrite avec les seules
images copiées.

    copy-images.py <images générées du jeu> <liste des sources de la branche> <destination>

La liste donne, une par ligne, les fichiers de assets/images/ dans la branche du site
(git ls-tree). Arrêt si une image de la carte a perdu une variante, ou si une source de la
branche n'a aucune variante : le dossier des images générées est alors à refaire
(npm run assets:generate).
"""

import json
import shutil
import sys
from pathlib import Path

SOURCE_ROOT = "assets/images/"
SOURCE_TYPES = (".png", ".jpg", ".jpeg")


def branch_sources(listing):
    """Sources d'images de la branche (chemins sous assets/images/), lues dans la liste."""
    # Chemin donné par scripts/bundle-www.sh sur le poste de construction, jamais par un tiers
    lines = listing.read_text(encoding="utf-8").splitlines()  # NOSONAR
    return {
        line[len(SOURCE_ROOT):]
        for line in lines
        if line.startswith(SOURCE_ROOT) and line.lower().endswith(SOURCE_TYPES)
    }


def sort_entries(image_map, generated, sources):
    """Images gardées, variantes qui leur manquent, variantes d'images retirées du jeu."""
    kept = {}
    missing = []
    removed = []
    for key, entry in image_map.items():
        variants = [generated / path for path in entry["resolutions"].values()]
        if entry["original"] in sources:
            missing += [str(path) for path in variants if not path.is_file()]
            kept[key] = entry
        else:
            removed += [path for path in variants if path.is_file()]
    return kept, missing, removed


def report_gaps(missing, without_variant):
    for path in missing[:10]:
        print(f"variante absente : {path}", file=sys.stderr)
    for source in without_variant[:10]:
        print(f"aucune variante pour : {SOURCE_ROOT}{source}", file=sys.stderr)
    print(
        f"{len(missing)} variantes absentes, {len(without_variant)} images sans variante : "
        "refaire les images générées du jeu (npm run assets:generate)",
        file=sys.stderr,
    )


def copy_variants(kept, generated, destination):
    """Copie les variantes des images gardées et réécrit leur carte ; rend leur nombre."""
    copied = 0
    for entry in kept.values():
        for path in entry["resolutions"].values():
            target = destination / path
            target.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(generated / path, target)
            copied += 1
    # Triée : l'ordre des fichiers sur le disque change d'un poste à l'autre, pas l'appli
    (destination / "image-map.json").write_text(
        json.dumps(kept, indent=2, ensure_ascii=False, sort_keys=True), encoding="utf-8"
    )
    return copied


def main() -> int:
    generated, listing, destination = (Path(arg) for arg in sys.argv[1:4])
    sources = branch_sources(listing)
    image_map = json.loads((generated / "image-map.json").read_text(encoding="utf-8"))
    kept, missing, removed = sort_entries(image_map, generated, sources)
    without_variant = sorted(sources - {entry["original"] for entry in kept.values()})
    if missing or without_variant:
        report_gaps(missing, without_variant)
        return 1

    copied = copy_variants(kept, generated, destination)
    removed_bytes = sum(path.stat().st_size for path in removed)
    print(
        f"images générées : {len(kept)} images, {copied} variantes copiées ; "
        f"{len(removed)} variantes d'images retirées du jeu laissées de côté "
        f"({removed_bytes / 2**20:.0f} Mo)"
    )
    return 0


if __name__ == "__main__":
    sys.exit(main())
