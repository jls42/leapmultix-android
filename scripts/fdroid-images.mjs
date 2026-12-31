#!/usr/bin/env node
// Refait les images légères (WebP) du jeu pour la variante F-Droid, à partir de ses originaux
// (PNG) et avec son propre générateur : mêmes réglages, mêmes octets que celles du site.
//
//   FETES_SEULES=lunarnewyear node scripts/fdroid-images.mjs <dépôt du jeu>
//
// - Seules les images que l'appli embarque sont refaites : celles de tous les jours, et celles des
//   fêtes de FETES_SEULES. sources.txt, à côté des images, dit lesquelles (bundle-www.sh le lit).
// - Une image par cœur du processeur à la fois : le générateur seul les fait l'une après l'autre.
// - sharp vient des dépendances du jeu si elles sont installées, sinon de celles de l'appli, qui en
//   fixe la version exacte (package.json) : une autre version donnerait d'autres octets.
// Résultat : <dépôt du jeu>/dist/assets/images. Sortie 1 : une image n'a pas pu être refaite.
import fs from 'node:fs';
import { createRequire } from 'node:module';
import os from 'node:os';
import path from 'node:path';
import { pathToFileURL } from 'node:url';
import { isOf } from './drop-seasons.mjs';

const OUTPUT = path.join('dist', 'assets', 'images');

/** Les fêtes dont l'appli n'embarque pas les images */
async function absentSeasons(game, only) {
  const { SEASONS } = await import(pathToFileURL(path.join(game, 'js', 'core', 'seasons.js')).href);
  const kept = only.split(',').map(id => id.trim()).filter(Boolean);
  const known = SEASONS.map(({ id }) => id);
  const unknown = kept.filter(id => !known.includes(id));
  if (unknown.length) throw new Error(`fête inconnue du jeu : ${unknown.join(', ')}`);
  return known.filter(id => !kept.includes(id));
}

/** Traite une liste à plusieurs en même temps, sans ordre */
async function inParallel(items, workers, task) {
  const queue = [...items];
  const work = async () => {
    for (let item = queue.shift(); item !== undefined; item = queue.shift()) await task(item);
  };
  await Promise.all(Array.from({ length: workers }, work));
}

async function main([folder]) {
  if (!folder) throw new Error('attendu : <dépôt du jeu>');
  if (process.env.FETES_SEULES === undefined) throw new Error('FETES_SEULES attendue (vide : aucune fête)');
  const game = path.resolve(folder);
  const absent = await absentSeasons(game, process.env.FETES_SEULES);
  const Generator = createRequire(path.join(game, 'package.json'))('./scripts/generate-responsive-assets.cjs');
  // Le générateur travaille dans le dossier courant
  process.chdir(game);
  const generator = new Generator();
  if (!generator.checkDependencies()) throw new Error('sharp introuvable');
  await generator.loadArcadeSources();
  const sources = generator
    .findSourceFiles()
    .filter(file => !absent.some(id => isOf(id, file)))
    .sort();
  if (!sources.length) throw new Error('aucune image dans le jeu');
  fs.rmSync(OUTPUT, { recursive: true, force: true });
  await inParallel(sources, os.availableParallelism(), file => generator.processFile(file));
  await generator.generateImageMap();
  fs.writeFileSync(path.join(OUTPUT, 'sources.txt'), sources.map(file => `${file.split(path.sep).join('/')}\n`).join(''));
  console.log(`images refaites : ${sources.length} originaux, ${generator.report.generatedFiles} images WebP`);
}

try {
  await main(process.argv.slice(2));
} catch (error) {
  console.error(`images F-Droid : ${error.message}`);
  process.exitCode = 1;
}
