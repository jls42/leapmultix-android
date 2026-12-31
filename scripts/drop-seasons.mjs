#!/usr/bin/env node
// Retire de www/ les images des fêtes que l'appli n'embarque pas, pour l'alléger : une fête
// pèse environ 70 Mo et ne sert que pendant ses dates.
//
//   node scripts/drop-seasons.mjs <www> [--absent halloween,…] [--proches jours] [--today AAAA-MM-JJ]
//
// - L'appli embarque la fête en cours et celles qui commencent bientôt : dans --proches jours
//   au plus, sinon la variable FETES_PROCHES_JOURS, sinon 14. Les autres ne sont pas embarquées,
//   et le journal dit avant quelle date publier la version suivante.
// - Fêtes à ne pas embarquer hors de ce délai : --absent, sinon la variable FETES_ABSENTES,
//   sinon toutes. Une liste vide (FETES_ABSENTES=) embarque tout. Un identifiant inconnu du
//   jeu arrête tout.
// - FETES_SEULES=lunarnewyear,… : exactement ces fêtes, quel que soit le jour ; vide, aucune. Le
//   résultat ne dépend plus de la date de la construction (variante F-Droid, reconstruite par
//   d'autres un autre jour).
// - Le jeu apprend quelles fêtes manquent par la balise « leapmultix-seasons-absent »
//   d'index.html : il ne demande alors aucune de leurs images.
// Dates et marques des fichiers viennent du site embarqué lui-même (www/js/core/seasons.js).
// Sortie 0 : fait et contrôlé. Sortie 1 : un arrêt, dit sur la sortie d'erreur.
import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';
import { pathToFileURL } from 'node:url';

/** Sans réglage, une fête qui commence dans ce délai (en jours) est embarquée */
export const KEEP_WITHIN_DAYS = 14;
/** Sans liste donnée : toutes les fêtes du jeu, hors celles qui sont en cours ou proches */
const EVERY_SEASON = Symbol('toutes les fêtes');
const META_EMPTY = '<meta name="leapmultix-seasons-absent" content="" />';
const DAY_MS = 86_400_000;
const NAMES = new Map([
  ['halloween', 'Halloween'],
  ['christmas', 'Noël'],
  ['newyear', 'Nouvel An'],
  ['lunarnewyear', 'Nouvel An chinois'],
]);

class Stop extends Error {}

const label = id => NAMES.get(id) ?? id;
const utc = (year, [month, day]) => Date.UTC(year, month - 1, day);
const french = time => new Date(time).toLocaleDateString('fr-FR', { timeZone: 'UTC' });

/** Options qui prennent une valeur, et le nom sous lequel elle se range */
const VALUED = new Map([
  ['--absent', 'absent'],
  ['--proches', 'within'],
  ['--today', 'today'],
]);

/** La valeur qui suit une option, retirée de la liste */
function valueOf(arg, rest) {
  if (!rest.length) throw new Stop(`${arg} : valeur attendue`);
  return rest.shift();
}

function parseArgs(argv, env) {
  const options = {
    www: null,
    absent: env.FETES_ABSENTES ?? EVERY_SEASON,
    within: env.FETES_PROCHES_JOURS ?? String(KEEP_WITHIN_DAYS),
    today: null,
    only: env.FETES_SEULES ?? null,
  };
  const rest = [...argv];
  while (rest.length) {
    const arg = rest.shift();
    const name = VALUED.get(arg);
    if (name) {
      Object.assign(options, { [name]: valueOf(arg, rest) });
    } else if (arg.startsWith('--') || options.www) {
      throw new Stop(`argument inattendu : ${arg}`);
    } else {
      options.www = arg;
    }
  }
  if (!options.www) throw new Stop('dossier www attendu');
  return options;
}

/** Délai (en jours entiers) sous lequel une fête à venir est embarquée */
function parseWithin(text) {
  if (!/^\d{1,3}$/.test(text)) {
    throw new Stop(`--proches : nombre de jours entre 0 et 999 attendu, reçu « ${text} »`);
  }
  return Number(text);
}

/** Date du jour à minuit UTC (seul le jour compte), ou celle de --today */
function parseToday(text) {
  if (text === null) {
    const now = new Date();
    return Date.UTC(now.getFullYear(), now.getMonth(), now.getDate());
  }
  const match = /^(\d{4})-(\d{2})-(\d{2})$/.exec(text);
  const time = match ? Date.UTC(Number(match[1]), Number(match[2]) - 1, Number(match[3])) : Number.NaN;
  if (Number.isNaN(time) || new Date(time).toISOString().slice(0, 10) !== text) {
    throw new Stop(`--today : date AAAA-MM-JJ attendue, reçu « ${text} »`);
  }
  return time;
}

/** Le module des fêtes du site embarqué, chargé depuis une copie (.mjs) hors du site */
export async function loadSeasons(www) {
  const source = path.join(www, 'js', 'core', 'seasons.js');
  if (!fs.existsSync(source)) throw new Stop(`introuvable : ${source}`);
  const work = fs.mkdtempSync(path.join(os.tmpdir(), 'leapmultix-fetes-'));
  try {
    const copy = path.join(work, 'seasons.mjs');
    fs.copyFileSync(source, copy);
    const seasons = await import(pathToFileURL(copy).href);
    for (const name of ['SEASONS', 'seasonDays', 'isSeasonalImage']) {
      if (!(name in seasons)) throw new Stop(`${source} n'exporte pas ${name}`);
    }
    return seasons;
  } finally {
    fs.rmSync(work, { recursive: true, force: true });
  }
}

/**
 * Prochaine édition d'une fête : celle en cours, sinon la première à venir.
 * @returns {{start: number, days: number}|null} days : jours avant son début (0 en cours) ;
 *   null quand aucune édition à venir n'est connue (fête à date mobile au bout de sa table)
 */
export function nextEdition(season, today, seasonDays) {
  const year = new Date(today).getUTCFullYear();
  // Une année sans date connue n'a pas cette fête : le jeu lui-même ne la montre pas
  const editions = [year - 1, year, year + 1].flatMap(start => {
    const days = seasonDays(season, start);
    if (!days) return [];
    const from = utc(start, days.from);
    const sameYearEnd = utc(start, days.to);
    return [{ from, to: sameYearEnd < from ? utc(start + 1, days.to) : sameYearEnd }];
  });
  const next = editions.find(edition => edition.to >= today);
  if (!next) return null;
  return { start: next.from, days: Math.max(0, Math.round((next.from - today) / DAY_MS)) };
}

/** Tous les fichiers sous un dossier (chemins relatifs) ; un lien n'est jamais suivi */
function listFiles(root) {
  const files = [];
  const walk = dir => {
    for (const entry of fs.readdirSync(path.join(root, dir), { withFileTypes: true })) {
      const relative = path.join(dir, entry.name);
      if (entry.isDirectory()) walk(relative);
      else files.push(relative);
    }
  };
  walk('');
  return files;
}

/** Le fichier porte-t-il la marque de cette fête (« _halloween_ », « -halloween. »…) ? */
const markOf = id => new RegExp(`[_-]${id}[_.-]`);
export const isOf = (id, file) => markOf(id).test(path.basename(file));

function writeFile(file, text) {
  const part = `${file}.part`;
  fs.writeFileSync(part, text);
  fs.renameSync(part, file);
}

/** Chemins de la liste hors ligne de sw.js (même lecture que bundle-www.sh) */
function precachePaths(www) {
  const lines = fs.readFileSync(path.join(www, 'sw.js'), 'utf8').split('\n');
  return lines.flatMap(line => /^ {2}'\/([^']+)'/.exec(line)?.[1] ?? []);
}

function readImageMap(www) {
  const file = path.join(www, 'assets', 'generated-images', 'image-map.json');
  if (!fs.existsSync(file)) throw new Stop(`introuvable : ${file}`);
  return { file, map: JSON.parse(fs.readFileSync(file, 'utf8')) };
}

const variantsOf = entry => Object.values(entry.resolutions ?? {});

/** Retire de la carte des images les entrées d'une fête absente (source ou variante marquée) */
function pruneImageMap(www, absentIds) {
  const { file, map } = readImageMap(www);
  const gone = entry =>
    [entry.original ?? '', ...variantsOf(entry)].some(name => absentIds.some(id => isOf(id, name)));
  const kept = Object.entries(map).filter(([, entry]) => !gone(entry));
  writeFile(file, JSON.stringify(Object.fromEntries(kept), null, 2));
  return Object.keys(map).length - kept.length;
}

const ORIGINAL_IMAGE = /^assets\/images\/(.+)\.png$/;

/**
 * Un PNG d'origine peut manquer quand la carte annonce ses variantes : le service worker garde
 * alors les variantes, jamais le PNG (scripts/unused-pngs.py ne l'embarque pas). Le contrôle
 * des variantes, plus bas, vérifie qu'elles sont bien là.
 */
function replacedByVariants(file, entries) {
  const base = ORIGINAL_IMAGE.exec(file)?.[1];
  return Boolean(base && variantsOf(entries.get(base) ?? {}).length);
}

/** Contrôles de fin : chacun rend la liste de ce qui ne va pas */
function finalProblems(www, absentIds) {
  const files = listFiles(www);
  const left = files.filter(file => absentIds.some(id => isOf(id, file)));
  const { map } = readImageMap(www);
  const entries = new Map(Object.entries(map));
  const offline = precachePaths(www).filter(
    file => !fs.existsSync(path.join(www, file)) && !replacedByVariants(file, entries)
  );
  const images = path.join(www, 'assets', 'generated-images');
  const variants = Object.values(map)
    .flatMap(variantsOf)
    .filter(variant => !fs.existsSync(path.join(images, variant)));
  return [
    ['fichier d’une fête absente encore là', left],
    ['fichier de la liste hors ligne (sw.js) absent', offline],
    ['variante citée par la carte des images absente', variants],
  ].filter(([, list]) => list.length);
}

function stopOn(problems) {
  if (!problems.length) return;
  const lines = problems.flatMap(([what, list]) => [
    `${what} : ${list.length}`,
    ...list.slice(0, 10).map(item => `  ${item}`),
  ]);
  throw new Stop(lines.join('\n'));
}

/** Chaque image de fête du site appartient à une fête connue, et à une seule */
function assertKnownSeasons(files, { SEASONS, isSeasonalImage }) {
  const strays = files.filter(file => {
    if (!isSeasonalImage(path.basename(file))) return false;
    return SEASONS.filter(({ id }) => isOf(id, file)).length !== 1;
  });
  stopOn(strays.length ? [['image de fête sans fête unique', strays]] : []);
}

/** Identifiants d'une liste écrite avec des virgules, sans doublon ; un inconnu arrête tout */
function parseSeasons(text, { SEASONS }) {
  const known = SEASONS.map(({ id }) => id);
  const asked = [...new Set(text.split(',').map(id => id.trim()).filter(Boolean))];
  const unknown = asked.filter(id => !known.includes(id));
  if (unknown.length) {
    throw new Stop(`fête inconnue du jeu : ${unknown.join(', ')} (${known.join(', ')})`);
  }
  return asked;
}

/** Répartit les fêtes listées : absentes pour de bon, ou embarquées (en cours ou proches) */
function sortSeasons(asked, seasons, { today, within }, log) {
  const known = new Map(seasons.SEASONS.map(season => [season.id, season]));
  const absent = [];
  for (const id of asked) {
    const next = nextEdition(known.get(id), today, seasons.seasonDays);
    if (!next) {
      log(`ATTENTION : ${label(id)} : date inconnue, embarquée par prudence`);
    } else if (next.days <= within) {
      const when = next.days === 0 ? 'en cours' : `commence le ${french(next.start)}, dans ${next.days} jours`;
      log(`fête embarquée : ${label(id)} (${when})`);
    } else {
      absent.push({ id, start: next.start, back: next.start - within * DAY_MS });
    }
  }
  return absent;
}

function removeFiles(www, files, absentIds) {
  let bytes = 0;
  const removed = files.filter(file => absentIds.some(id => isOf(id, file)));
  for (const file of removed) {
    const full = path.join(www, file);
    bytes += fs.statSync(full).size;
    fs.unlinkSync(full);
  }
  return { count: removed.length, bytes };
}

export async function main(argv, { env = process.env, log = console.log } = {}) {
  const options = parseArgs(argv, env);
  const today = parseToday(options.today);
  const within = parseWithin(options.within);
  const seasons = await loadSeasons(options.www);
  const asked =
    options.absent === EVERY_SEASON
      ? seasons.SEASONS.map(({ id }) => id)
      : parseSeasons(options.absent, seasons);
  // Liste exacte (FETES_SEULES) : la date du jour ne compte plus
  const only = options.only === null ? null : parseSeasons(options.only, seasons);
  const absent = only
    ? seasons.SEASONS.filter(({ id }) => !only.includes(id))
    : sortSeasons(asked, seasons, { today, within }, log);
  const absentIds = absent.map(({ id }) => id);

  // La balise d'abord : sans elle, le jeu demanderait des images qui ne sont plus là
  const indexFile = path.join(options.www, 'index.html');
  const page = fs.readFileSync(indexFile, 'utf8');
  if (page.split(META_EMPTY).length !== 2) {
    throw new Stop(`balise des fêtes absentes introuvable (ou en double) dans ${indexFile}`);
  }
  const files = listFiles(options.www);
  assertKnownSeasons(files, seasons);

  const embarked = seasons.SEASONS.map(({ id }) => id).filter(id => !absentIds.includes(id));
  log(`fêtes embarquées : ${embarked.map(label).join(', ') || 'aucune'}`);
  if (!absent.length) {
    stopOn(finalProblems(options.www, absentIds));
    log('fêtes absentes : aucune');
    return;
  }
  const removed = removeFiles(options.www, files, absentIds);
  const entries = pruneImageMap(options.www, absentIds);
  writeFile(indexFile, page.replace(META_EMPTY, META_EMPTY.replace('""', `"${absentIds.join(',')}"`)));
  stopOn(finalProblems(options.www, absentIds));
  const summary =
    `retiré : ${removed.count} fichiers, ${(removed.bytes / 2 ** 20).toFixed(1)} Mo, ` +
    `${entries} images de la carte`;
  if (only) {
    log(`fêtes absentes (liste fixe, FETES_SEULES) : ${absentIds.map(label).join(', ')}\n${summary}`);
    return;
  }
  for (const { id, start, back } of absent) {
    log(
      `fête absente : ${label(id)} (prochaine le ${french(start)}) ; ` +
        `une appli construite à partir du ${french(back)} la reprend`
    );
  }
  log(summary);
  const [soonest] = absent.toSorted((a, b) => a.start - b.start);
  log(
    `PROCHAINE VERSION : ${label(soonest.id)} commence le ${french(soonest.start)} ; sans une ` +
      `appli construite à partir du ${french(soonest.back)} et publiée avant, le jeu y garde ` +
      `son dessin classique`
  );
}

if (process.argv[1] && path.resolve(process.argv[1]) === path.resolve(import.meta.filename)) {
  try {
    await main(process.argv.slice(2));
  } catch (error) {
    console.error(error instanceof Stop ? `fêtes : ${error.message}` : error);
    process.exitCode = 1;
  }
}
