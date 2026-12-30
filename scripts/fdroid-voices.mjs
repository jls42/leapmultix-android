#!/usr/bin/env node
// Voix enregistrées de la variante F-Droid : pose dans www/voice/ les clips des voix libres que
// nomme scripts/fdroid/voices.json, et elles seules, avec l'index que lit le jeu.
//
//   node scripts/fdroid-voices.mjs <www> <dépôt du jeu> <dossier des voix libres>
//
// - Dossier des voix libres : opus/<langue>/<version>.json (l'empreinte de chaque clip) et
//   opus/<langue>/<version>/<clip>.ogg. Rien n'y est encodé ni choisi : un encodeur d'une autre
//   version donnerait d'autres octets, et F-Droid ne retrouverait pas la même appli que nous.
// - Le manifeste est comparé à l'empreinte de voices.json, chaque clip à celle du manifeste.
// - Une voix d'un service qui n'autorise pas la redistribution libre (ElevenLabs) est refusée.
// - Chaque phrase du jeu doit avoir son clip : sinon le jeu lirait avec la voix de l'appareil
//   au milieu d'une partie.
// - Dans les autres langues, la voix de l'appareil est allumée d'office (balise de la page).
// Sortie 0 : fait et contrôlé. Sortie 1 : un arrêt, dit sur la sortie d'erreur.
import { execFileSync } from 'node:child_process';
import crypto from 'node:crypto';
import fs from 'node:fs';
import { createRequire } from 'node:module';
import path from 'node:path';

/** Services dont les conditions laissent publier les voix sous licence libre */
const FREE_PROVIDERS = new Set(['google', 'mistral']);
const LANG = /^[a-z]{2}$/;
const VERSION = /^[a-z]+-v\d+-\d+$/;
const CLIP = /^[0-9a-z]+$/;
const METAS = [
  ['leapmultix-voice-base', '/voice/'],
  ['leapmultix-device-voice', 'on'],
];

class Stop extends Error {}

const sha256 = data => crypto.createHash('sha256').update(data).digest('hex');

// Lecture et écriture, à un seul endroit : les dossiers sont donnés par scripts/bundle-www.sh sur le
// poste de construction, jamais par un tiers ; langue, version et nom de clip, lus dans un fichier,
// sont vérifiés (LANG, VERSION, CLIP) avant de faire partie d'un chemin.
/** Contenu d'un fichier, ou null s'il n'existe pas */
function read(file) {
  try {
    // eslint-disable-next-line security/detect-non-literal-fs-filename -- voir ci-dessus
    return fs.readFileSync(file);
  } catch (error) {
    if (error.code === 'ENOENT') return null;
    throw error;
  }
}

function write(file, data) {
  // eslint-disable-next-line security/detect-non-literal-fs-filename -- voir ci-dessus
  fs.mkdirSync(path.dirname(file), { recursive: true });
  // eslint-disable-next-line security/detect-non-literal-fs-filename -- voir ci-dessus
  fs.writeFileSync(file, data);
}

// eslint-disable-next-line security/detect-non-literal-fs-filename -- voir ci-dessus
const list = dir => fs.readdirSync(dir);

/** Les voix demandées, vérifiées : langue, version, service libre */
export function readVoices(file) {
  const { languages } = JSON.parse(read(file));
  const voices = Object.entries(languages).map(([lang, voice]) => ({ lang, ...voice }));
  if (!voices.length) throw new Stop(`${file} : aucune voix`);
  for (const { lang, voice, version, provider } of voices) {
    if (!LANG.test(lang) || !VERSION.test(version) || !version.startsWith(`${voice}-`)) {
      throw new Stop(`${file} : voix mal décrite (${lang})`);
    }
    if (!FREE_PROVIDERS.has(provider)) {
      throw new Stop(`${file} : ${version} (${lang}) vient de « ${provider} », qui n'est pas libre`);
    }
  }
  return voices;
}

/** Les clips d'une voix et leurs empreintes, d'un manifeste comparé à celle de voices.json */
function readManifest(source, { lang, version, manifest }) {
  const file = path.join(source, 'opus', lang, `${version}.json`);
  const data = read(file);
  if (!data) throw new Stop(`voix libre introuvable : ${file}`);
  if (sha256(data) !== manifest) {
    throw new Stop(`${file} : empreinte ${sha256(data)}, attendue « ${manifest} » (voices.json)`);
  }
  const clips = new Map(Object.entries(JSON.parse(data).clips));
  if ([...clips.keys()].some(key => !CLIP.test(key))) throw new Stop(`${file} : nom de clip inattendu`);
  return clips;
}

/** Copie les clips d'une voix dans le site, chacun comparé à son empreinte ; rend leurs noms */
export function placeClips(source, www, voice) {
  const clips = readManifest(source, voice);
  const from = path.join(source, 'opus', voice.lang, voice.version);
  const to = path.join(www, 'voice', voice.lang, voice.version);
  const strays = list(from).filter(name => !name.endsWith('.ogg') || !clips.has(name.slice(0, -4)));
  if (strays.length) throw new Stop(`${from} : ${strays.length} fichiers en trop (${strays[0]})`);
  for (const [key, clip] of clips) {
    const sound = read(path.join(from, `${key}.ogg`));
    if (!sound || sha256(sound) !== clip.sha256) {
      throw new Stop(`clip absent ou changé : ${voice.lang}/${voice.version}/${key}.ogg`);
    }
    write(path.join(to, `${key}.ogg`), sound);
  }
  return new Set(clips.keys());
}

/** Phrases du jeu sans clip dans cette voix (corpus.mjs les donne une par ligne, avec leur clé) */
function phrasesWithoutClip(game, lang, keys) {
  const corpus = path.join(game, 'scripts', 'voice', 'corpus.mjs');
  const lines = execFileSync(process.execPath, [corpus, '--list', lang], {
    cwd: game,
    encoding: 'utf8',
    maxBuffer: 64 * 1024 * 1024,
  });
  const phrases = lines.split('\n').filter(Boolean).map(line => JSON.parse(line));
  if (!phrases.length || phrases.some(({ text, key }) => !text || !key)) {
    throw new Stop(`liste des phrases du jeu illisible en « ${lang} »`);
  }
  return phrases.filter(({ key }) => !keys.has(key)).map(({ text }) => text);
}

/** L'index que lit le jeu : ces voix, en Opus, allumées d'office */
export function voiceIndex(schema, voices) {
  const entry = ({ voice, version, provider }) => ({
    voice,
    version,
    format: 'opus',
    audience: 'all',
    defaultOn: true,
    provider,
  });
  return { schema, languages: Object.fromEntries(voices.map(voice => [voice.lang, entry(voice)])) };
}

function fillMetas(www) {
  const file = path.join(www, 'index.html');
  let page = String(read(file));
  for (const [name, value] of METAS) {
    const empty = `<meta name="${name}" content="" />`;
    if (page.split(empty).length !== 2) throw new Stop(`balise ${name} introuvable dans ${file}`);
    page = page.replace(empty, `<meta name="${name}" content="${value}" />`);
  }
  write(file, page);
}

function main([www, game, source]) {
  if (!source) throw new Stop('attendu : <www> <dépôt du jeu> <dossier des voix libres>');
  // Les règles de l'index sont celles du jeu lui-même
  const fromGame = createRequire(path.resolve(game, 'package.json'));
  const { VOICE_KEY_SCHEMA } = fromGame('./js/core/spoken-text.js');
  const { parseVoiceIndex } = fromGame('./js/core/voice-index.js');
  const voices = readVoices(path.join(import.meta.dirname, 'fdroid', 'voices.json'));
  for (const voice of voices) {
    const keys = placeClips(source, www, voice);
    const silent = phrasesWithoutClip(game, voice.lang, keys);
    if (silent.length) {
      throw new Stop(`${voice.lang} ${voice.version} : ${silent.length} phrases sans clip (« ${silent[0]} »)`);
    }
    console.log(`voix ${voice.lang} (${voice.version}) : ${keys.size} clips, toutes les phrases du jeu`);
  }
  const index = voiceIndex(VOICE_KEY_SCHEMA, voices);
  const accepted = new Map(Object.entries(parseVoiceIndex(index)?.languages ?? {}));
  if (voices.some(({ lang, version }) => accepted.get(lang)?.version !== version)) {
    throw new Stop('index des voix refusé par le jeu');
  }
  write(path.join(www, 'voice', 'index.json'), `${JSON.stringify(index, null, 2)}\n`);
  fillMetas(www);
}

if (process.argv[1] && path.resolve(process.argv[1]) === path.resolve(import.meta.filename)) {
  try {
    main(process.argv.slice(2));
  } catch (error) {
    console.error(error instanceof Stop ? `voix F-Droid : ${error.message}` : error);
    process.exitCode = 1;
  }
}
