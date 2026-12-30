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
import path from 'node:path';
import { pathToFileURL } from 'node:url';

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

/** Les voix demandées, vérifiées : langue, version, service libre */
export function readVoices(file) {
  const { languages } = JSON.parse(fs.readFileSync(file, 'utf8'));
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

/** Copie les clips d'une voix dans le site, chacun comparé à son empreinte ; rend leurs noms */
export function placeClips(source, www, { lang, version, manifest }) {
  const file = path.join(source, 'opus', lang, `${version}.json`);
  if (!fs.existsSync(file)) throw new Stop(`voix libre introuvable : ${file}`);
  const data = fs.readFileSync(file);
  if (sha256(data) !== manifest) {
    throw new Stop(`${file} : empreinte ${sha256(data)}, attendue « ${manifest} » (voices.json)`);
  }
  const clips = new Map(Object.entries(JSON.parse(data).clips));
  const from = path.join(source, 'opus', lang, version);
  const wanted = new Set([...clips.keys()].map(key => `${key}.ogg`));
  const strays = fs.readdirSync(from).filter(name => !wanted.has(name));
  if (strays.length) throw new Stop(`${from} : ${strays.length} fichiers en trop (${strays[0]})`);
  const to = path.join(www, 'voice', lang, version);
  fs.mkdirSync(to, { recursive: true });
  for (const [key, clip] of clips) {
    if (!CLIP.test(key)) throw new Stop(`${file} : nom de clip inattendu`);
    const name = `${key}.ogg`;
    const sound = fs.existsSync(path.join(from, name)) && fs.readFileSync(path.join(from, name));
    if (!sound || sha256(sound) !== clip.sha256) throw new Stop(`clip absent ou changé : ${lang}/${version}/${name}`);
    fs.writeFileSync(path.join(to, name), sound);
  }
  return new Set(clips.keys());
}

/** Phrases du jeu sans clip dans cette voix (corpus.mjs les donne une par ligne, avec leur clé) */
function phrasesWithoutClip(game, lang, keys) {
  const corpus = path.join(game, 'scripts', 'voice', 'corpus.mjs');
  const list = execFileSync(process.execPath, [corpus, '--list', lang], {
    cwd: game,
    encoding: 'utf8',
    maxBuffer: 64 * 1024 * 1024,
  });
  const phrases = list.split('\n').filter(Boolean).map(line => JSON.parse(line));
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
  let page = fs.readFileSync(file, 'utf8');
  for (const [name, value] of METAS) {
    const empty = `<meta name="${name}" content="" />`;
    if (page.split(empty).length !== 2) throw new Stop(`balise ${name} introuvable dans ${file}`);
    page = page.replace(empty, `<meta name="${name}" content="${value}" />`);
  }
  fs.writeFileSync(file, page);
}

async function main([www, game, source]) {
  if (!source) throw new Stop('attendu : <www> <dépôt du jeu> <dossier des voix libres>');
  const load = name => import(pathToFileURL(path.resolve(game, 'js', 'core', name)).href);
  const { VOICE_KEY_SCHEMA } = await load('spoken-text.js');
  const { parseVoiceIndex } = await load('voice-index.js');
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
  const read = parseVoiceIndex(index);
  if (voices.some(({ lang, version }) => read?.languages[lang]?.version !== version)) {
    throw new Stop("index des voix refusé par le jeu");
  }
  fs.writeFileSync(path.join(www, 'voice', 'index.json'), `${JSON.stringify(index, null, 2)}\n`);
  fillMetas(www);
}

if (process.argv[1] && path.resolve(process.argv[1]) === path.resolve(import.meta.filename)) {
  try {
    await main(process.argv.slice(2));
  } catch (error) {
    console.error(error instanceof Stop ? `voix F-Droid : ${error.message}` : error);
    process.exitCode = 1;
  }
}
