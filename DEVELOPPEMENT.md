# Construire et publier LeapMultix pour Android

Documentation de travail du dépôt : comment l'appli se construit à partir du jeu, ce qui
l'allège, comment elle se publie sur Google Play, et pourquoi chaque réglage d'Android est ce
qu'il est. La présentation de l'appli est dans [README.md](README.md).

Ce dépôt se clone à côté de celui du jeu (`LEAPMULTIX_REPO` pour un autre emplacement).

## Refaire l'appli

```bash
scripts/build-aab.sh main     # site de la branche donnée, packs, AAB, APK du téléphone, installation
SKIP_SITE=1 scripts/build-aab.sh   # même chose sans refaire www/ ni les packs
DEVICE=<id> scripts/build-aab.sh   # un autre téléphone que le premier de « adb devices »
```

Étapes du script :

1. `scripts/bundle-www.sh <branche>` : `www/`, le site de la branche (`git archive`), sans les
   sources PNG en haute définition, avec les variantes WebP des images de cette branche
   (`scripts/copy-images.py` : celles d'images retirées du jeu, que le dossier de travail garde,
   n'entrent pas dans l'appli), sans les images d'une fête lointaine, et avec la voix
   enregistrée en Opus (« Une appli plus légère que le site », plus bas).
2. `node_modules/.bin/cap sync android` (la CLI de Capacitor installée par `npm ci`) : copie
   `www/` dans l'appli.
3. `scripts/pack-assets.sh` : déplace les images dans un pack d'éléments livré à l'installation
   (`images_pack`, Play Asset Delivery) et range la voix de chaque langue dans une ressource de
   cette langue (`res/raw-<langue>/`, `scripts/pack-voice.py`) : Google Play ne livre à un
   téléphone que la voix de ses langues, et l'appli sert chaque clip au jeu depuis cette
   ressource (`VoiceClips.java`).
4. `./gradlew --no-daemon bundlePlayDebug` : l'AAB de débogage.
5. bundletool 1.18.3 : les APK du téléphone tirés de l'AAB, comme le ferait le Play Store,
   signés par la clé de débogage standard (`~/.config/.android/debug.keystore`), leur taille,
   puis leur installation par-dessus l'appli en place. **Jamais de désinstallation** : elle
   effacerait les profils des joueurs.

## Une appli plus légère que le site

L'appli embarque tout le jeu pour jouer sans réseau. Deux choix de `scripts/bundle-www.sh`
l'allègent, sans rien changer au site :

- **La voix enregistrée est en Opus.** Le site sert ses clips en MP3, que tous les navigateurs
  lisent ; l'appli n'a qu'un lecteur, celui d'Android, qui lit l'Opus. Les mêmes clips,
  convertis à 24 kb/s, pèsent près de trois fois moins. Ils se préparent une fois dans le dépôt
  des voix, depuis le dépôt du jeu (`node scripts/voice/opus.mjs --out <dépôt des voix>
  --lang <langue>`), et après chaque nouvelle phrase enregistrée. La construction ne convertit
  rien : elle prend les clips prêts, et s'arrête si l'un manque ou a changé
  (`scripts/check-voice-clips.py` compare ensuite le site embarqué au manifeste des clips).
  Elle embarque la voix des langues que le jeu ouvre et pour lesquelles il en a une
  (`scripts/voice-languages.sh`, lu dans `js/core/languages.js` de la branche) : une langue
  encore fermée n'entre pas dans l'appli, même enregistrée.
- **Une seule fête à la fois.** Les images de chaque fête (personnages costumés, fonds,
  logos) pèsent environ 70 Mo. `scripts/drop-seasons.mjs` ne garde que celles de la fête en
  cours et des fêtes qui commencent dans 14 jours au plus, et écrit dans `index.html` quelles
  fêtes manquent : le jeu ne demande alors aucune de leurs images, et garde ses couleurs et
  ses dessins ordinaires pendant une fête que l'appli n'a pas.
  - **Une version par fête.** Le journal de la construction donne la date de la fête
    suivante et le premier jour où une construction l'embarque (ligne « PROCHAINE
    VERSION ») : publier cette version avant le début de la fête, examen de Google compris.
    Sans elle, le jeu reste en dessin classique pendant cette fête.
  - Du 13 au 26 décembre, une construction embarque Noël et le Nouvel An, qui se suivent
    sans un jour d'écart : la version pèse alors une fête de plus.
  - `FETES_PROCHES_JOURS=30 scripts/build-aab.sh main` allonge le délai ;
    `FETES_ABSENTES= scripts/build-aab.sh main` (liste vide) embarque toutes les fêtes, et
    `FETES_ABSENTES=halloween` ne retire que celle-là (hors de ce délai). Les identifiants
    sont ceux de `js/core/seasons.js` du jeu ; un identifiant inconnu arrête la construction.

## Construire sans la voix enregistrée

Les clips de la voix enregistrée viennent d'un dépôt privé, cherché à côté de celui du jeu
(`../leapmultix-voices`, ou `LEAPMULTIX_VOICES`). Sans lui, la construction s'arrête et le dit.
Pour construire quand même l'appli, sans voix enregistrée :

```bash
SANS_VOIX=1 scripts/build-aab.sh main
```

- C'est un choix à dire, jamais deviné : un dépôt des voix introuvable ne produit pas en silence
  une appli sans voix.
- L'appli ne porte alors que la ressource de voix sans langue (`res/raw/`, suivie par git, sans
  aucun clip) ; dans l'appli complète, la voix pèse environ 70 Mo par langue (489 Mo pour les
  trois quand les clips étaient en MP3).
- Les voix Marie, Jane et Sulafat sont aussi publiées sous AGPL-3.0-or-later, en MP3, dans
  [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). La construction ne les
  lit pas encore : elle attend les clips Opus du dépôt privé.
- Dans cette appli, le jeu lit avec la synthèse vocale du téléphone (plugin `LeapMultixSpeech`,
  ci-dessous) : la page de l'appli n'a pas celle d'un navigateur.
- `scripts/build-release.sh` refuse `SANS_VOIX=1`, et vérifie dans l'AAB produit que chacune des
  trois langues a tous ses clips, en Opus, sans un seul MP3 : une appli publiée embarque
  toujours la voix enregistrée.

## Publier sur le Play Store

```bash
scripts/build-release.sh main            # AAB de publication signé, contrôlé, prêt à envoyer
REVISION=1 scripts/build-release.sh main # seconde publication d'un même site
```

- **Numéro de version** tiré du site embarqué : v92 donne `versionCode` 9200 et `versionName`
  v92 (v92.1 pour `REVISION=1`). Le Play Store refuse un numéro déjà envoyé, même d'une version
  retirée.
- **Clé d'envoi**, une fois pour toutes, par le propriétaire dans son propre terminal, hors du
  dépôt, sauvegardée, mots de passe dans un gestionnaire :
  `keytool -genkeypair -v -keystore ~/leapmultix-upload.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000`.
  Puis quatre lignes dans `~/.gradle/gradle.properties`, jamais dans le dépôt :
  `leapmultixUploadStoreFile` (chemin absolu du `.jks`), `leapmultixUploadStorePassword`,
  `leapmultixUploadKeyAlias` (`upload`), `leapmultixUploadKeyPassword`. Le script ne les lit
  pas : seul Gradle s'en sert.
- **Contrôles** du script : numéro attendu, appli non débogable, signature présente et qui n'est
  pas la clé de débogage (sinon il échoue, et « AAB NON SIGNÉ » sans clé), taille des modules.
- **Contenu** (`scripts/check-bundle.sh <fichier .aab>`, lancé par les deux scripts de
  construction) : le jeu et rien d'autre. Refusés : un type de fichier inattendu dans le site
  embarqué, un fichier caché ou de travail (`.env`, `.md`, scripts, tests, cartes de sources),
  un chemin du poste de construction, une clé ou un jeton, une adresse e-mail autre que celle
  du contact, une trace du dépôt, une image d'une fête que le site embarqué dit absente. Tout
  ce qui n'est ni son, ni image, ni vidéo, ni police est
  lu, code compilé compris. Un build de débogage garde les chemins de ses ressources :
  `--debug` les tolère, et lui seul.
- **Envoi** : Play Console, Test fermé, nouvelle version, l'AAB de
  `android/app/build/outputs/bundle/playRelease/`. Google re-signe l'appli avec sa propre clé.
- **Un téléphone qui porte l'appli de débogage** ne peut pas recevoir celle du Play Store
  par-dessus : elle est signée par une autre clé, et la désinstallation effacerait les profils.
  Y tester depuis le Play Store suppose d'accepter cette perte ; sinon, un autre téléphone.

## Construire la variante F-Droid

```bash
git submodule update --init jeu                       # le jeu à son commit exact (près de 2 Go)
npm ci --ignore-scripts
python3 -I scripts/fetch-fdroid-voices.py voix-libres # les deux voix, comparées à leur empreinte
scripts/build-fdroid.sh                               # APK de publication, non signé, contrôlé
TYPE=debug scripts/build-fdroid.sh                    # APK d'essai, signé par la clé de débogage
LEAPMULTIX_REPO=../leapmultix scripts/build-fdroid.sh ma-branche   # essai avec un autre jeu
```

F-Droid n'accepte que des bibliothèques libres et construit lui-même l'appli depuis les sources.
Le dépôt a donc deux variantes (`productFlavors` d'`android/app/build.gradle`) : `src/main` est
commun, `src/play` et `src/fdroid` donnent chacun leur version des mêmes classes.

| | Google Play (`play`) | F-Droid (`fdroid`) |
| --- | --- | --- |
| Identifiant | `org.jls42.leapmultix` | `org.jls42.leapmultix.fdroid` |
| Fichier | AAB et son pack d'images | un seul APK, images comprises |
| Mises à jour (`UpdatePrompt`) | écran de Google Play au lancement | par l'appli F-Droid |
| Voix enregistrée | une par langue ouverte ; les autres langues du téléphone se téléchargent (`VoiceLanguages`) | français et anglais, dans l'APK ; ailleurs, la voix de l'appareil, allumée d'office |
| Ressources livrées après coup (`SplitResources`) | `SplitCompat` | aucune |
| Fêtes | celle en cours et les proches | une liste fixe (`FETES` de `prepare-fdroid.sh`) |
| Le jeu | le dépôt voisin, à la branche donnée | le sous-module `jeu/`, à son commit exact |
| Numéro de version | tiré du site embarqué | écrit dans `scripts/fdroid/version.txt`, comparé au site |
| Accès à Internet | autorisé | refusé par Android (`src/fdroid/AndroidManifest.xml`) |

- **Deux applis pour Android** : elles s'installent côte à côte, chacune avec ses joueurs. La
  « Sauvegarde des joueurs » du jeu les passe de l'une à l'autre.
- **Sans accès à Internet** : tout est dans l'APK. Avec l'autorisation, la WebView interroge
  d'elle-même le service de saisie automatique de Google dès qu'une page a un champ à remplir
  (`content-autofill.googleapis.com`, constaté avec la WebView 113). Les liens s'ouvrent dans le
  navigateur du téléphone.
- **Deux voix libres** : Marie (Mistral AI) en français, Sulafat (Google) en anglais, nommées avec leur
  empreinte dans `scripts/fdroid/voices.json`. Lucie (ElevenLabs) n'est pas libre et n'y entre jamais.
  Les clips en Opus sont lus dans `voix-libres/`, que remplit `fetch-fdroid-voices.py` (ou dans
  `LEAPMULTIX_VOIX_LIBRES`) :
  ils sont déjà encodés, car un autre encodeur donnerait d'autres octets. `fdroid-voices.mjs` les pose
  dans le site, `check-fdroid-voices.py` vérifie que l'APK a ces deux voix et aucune autre.
- **Voix de l'appareil allumée d'office** dans les autres langues : balise `leapmultix-device-voice`.
- **Une liste fixe de fêtes** (`FETES_SEULES`) : la même version doit donner la même appli chez F-Droid,
  quel que soit le jour. À chaque version, mettre dans `FETES` (`prepare-fdroid.sh`) la fête qui arrive.
- **Ses textes** (`scripts/fdroid/`, posés par `scripts/app-texts.py --fdroid`) : questions fréquentes
  et « À propos » dans chaque langue du jeu, politique de confidentialité et note des mentions
  légales, sans Google Play et avec ces deux voix. Les liens vers la fiche Google Play et leurs badges
  partent. Le script échoue si un passage remplacé de la politique a changé, si une réponse ne donne
  plus les mêmes nombres que le jeu, ou si un texte montré au joueur nomme encore Google Play.
- `scripts/check-fdroid.sh <fichier .apk>`, lancé par le script et par la CI, refuse un APK qui
  contiendrait du code de Google Play ou demanderait l'accès à Internet.
- **`scripts/prepare-fdroid.sh`** fait tout ce qui précède Gradle, sans SDK ni réseau : F-Droid lance
  ce même script. Rien de propre à une version n'est dans sa recette ; tout est ici, au commit de
  l'étiquette git : le commit du jeu, les empreintes des voix, la fête, le numéro.
- **Images refaites depuis les originaux** (`scripts/fdroid-images.mjs`), avec le générateur du jeu :
  mêmes octets que celles du site. `sharp` est donc fixé à une version exacte, celle du jeu ; en
  changer change les images.

### Publier une version sur F-Droid

F-Droid reconstruit l'appli depuis l'étiquette git et compare son APK au nôtre : s'ils sont
identiques, il publie le nôtre, avec la signature du propriétaire.

1. Avancer le jeu : `git -C jeu fetch && git -C jeu checkout <commit>`, puis `git add jeu`.
2. Écrire le numéro dans `scripts/fdroid/version.txt` : v140 donne `versionCode=14000`. Une
   correction de l'appli avec le même jeu donne 14001 et `v140.1`.
3. Vérifier `FETES` dans `scripts/prepare-fdroid.sh`, et écrire les nouveautés dans
   `fastlane/metadata/android/<langue>/changelogs/14000.txt` (500 caractères au plus).
4. `scripts/build-fdroid.sh`, essai dans l'appli, puis fusionner.
5. Le propriétaire signe l'APK dans son terminal, avec sa clé, la même à chaque version ; elle ne
   quitte jamais son poste : `scripts/sign-fdroid.sh <clé .jks>`. Ne pas signer autrement : le
   réglage habituel d'`apksigner` 35 et plus donne un APK que F-Droid refuse.
6. Étiqueter le commit (`v140`), et joindre l'APK signé à la version GitHub du même nom, sous le nom
   `leapmultix-fdroid-v140.apk`. F-Droid voit l'étiquette et fait le reste.

La liste à cocher est dans le skill `publishing-on-fdroid`.

**Rejouer la construction de F-Droid** (à faire quand la préparation, les dépendances ou Gradle changent) :
dans son image `registry.gitlab.com/fdroid/fdroidserver:buildserver-trixie`, avec `fdroidserver`, suivre les
étapes « fdroid build » de [`.gitlab-ci.yml`](https://gitlab.com/fdroid/fdroiddata/-/blob/master/.gitlab-ci.yml)
sur la recette `metadata/org.jls42.leapmultix.fdroid.yml`. Compter 2 Go de téléchargement et 7 minutes.
L'APK obtenu doit avoir le même `sha256sum` que celui de `build-fdroid.sh`.

## Outils

- **JDK 21** du système (`/usr/lib/jvm/java-21-openjdk-amd64`), Capacitor 8 compilant en
  Java 21.
- **SDK Android** dans `~/Android/Sdk` : `android/local.properties` (non versionné) contient
  `sdk.dir=/home/<utilisateur>/Android/Sdk`.
- **bundletool** dans `~/Android/bundletool/bundletool-all-1.18.3.jar`.
- Gradle en `--no-daemon` : le démon disparaissait en pleine construction.

## Réglages

- **Capacitor 8.6.2**, Android Gradle Plugin 8.13, Gradle 8.14.3, `compileSdk` et `targetSdk`
  36, `minSdk` 24.
- **Packs d'éléments** livrés à l'installation (`assetPacks` dans `android/app/build.gradle`) :
  le module de base reste sous la limite de 500 Mo compressés du Play Store, 4 Go en tout par
  appareil.
- **Barres d'Android cachées** (plugin System Bars, zones sûres gérées en natif) ; le site
  garde la page hors de l'encoche de la caméra.
- **Plein écran des jeux d'Arcade** : le client de Capacitor refusait la demande de la page (API
  Fullscreen) ; celui de `MainActivity` pose la vue plein écran par-dessus tout, et le bouton
  retour en sort d'abord.
- **Bouton retour** : hors plein écran, `MainActivity` demande au jeu de revenir à l'écran
  précédent (événement `backbutton` envoyé à la page, que le jeu annule quand il a reculé :
  `js/back-navigation.js`). Sur le premier écran, pendant l'image de bienvenue ou sans réponse
  du jeu en une seconde, l'appli se ferme comme avant : le bouton ne reste jamais sans effet.
- **Portrait et paysage** : aucune orientation imposée (`AndroidManifest.xml`) ; le site a une
  mise en page pour le téléphone tourné, et une rotation ne recharge pas la partie
  (`configChanges`). L'appli reste déclarée « jeu ».
- **Mise à jour par l'écran de Google Play** (`UpdatePrompt`) : au lancement, une fois le jeu
  affiché, l'appli demande au Play Store du téléphone si une version plus récente existe
  (bibliothèque de Google Play `app-update`, mise à jour immédiate). Google Play affiche alors son
  propre écran, dans la langue du téléphone ; acceptée, la mise à jour montre son avancement
  par-dessus le jeu, s'installe et relance l'appli toute seule ; interrompue (appli quittée
  pendant l'écran), elle reprend au retour au premier plan (`onResume`) ; refusée ou en échec, le
  jeu s'ouvre normalement et la même version n'est reproposée qu'après trois jours. Sans Play
  Store (appli d'essai), rien ne s'affiche. Les tests unitaires jouent le Play Store
  (`FakeAppUpdateManager`) ; l'écran ne se prouve que sur une appli installée depuis Google Play,
  avec une version plus récente publiée.
- **Voix enregistrée** embarquée dans le pack voix, servie sous `/voice/` comme sur le site,
  mais en Opus (fichiers `.ogg`) : l'index des voix du site embarqué annonce ce format, et le
  jeu demande alors les clips sous ce nom.
- **Plausible** : aucune mesure dans l'appli. `bundle-www.sh` retire d'`index.html` les blocs qui
  la lancent, puis le traceur lui-même (`js/plausible-init.js`, `js/vendor/plausible.js`) et ses
  deux lignes de la liste hors ligne ; `check-bundle.sh` refuse un build où il reviendrait.
- **Textes propres à l'appli** (`scripts/app-texts.py`, appelé par `bundle-www.sh`) : l'écran
  « Politique de confidentialité » montre la politique de l'appli (`confidentialite-android.html`
  du site, la même que sur la fiche Google Play), les mentions légales disent qu'elles décrivent
  le site, et les textes qui parlent du site décrivent l'appli, dans chaque langue du jeu
  (questions fréquentes : hors ligne, écrans, données, voix ; voix d'« À propos » ; note de
  confidentialité de l'accueil). Le français, l'anglais, l'espagnol et le portugais sont
  écrits dans le script ; chaque autre langue a son fichier `scripts/app-texts/<langue>.json`.
  Une langue à voix enregistrée (allemand, italien, japonais, coréen) y décrit sa voix et
  ajoute `phone_voice` ; les autres disent que le jeu y lit avec la voix du téléphone.
  `bundle-www.sh` lui donne les langues dont l'appli embarque la voix : il échoue si l'une ne
  décrit pas sa voix, ou si une langue sans voix dans l'appli en promet une. Les données pour
  moteurs de recherche (JSON-LD) partent. Le script échoue si un texte attendu ne se trouve plus dans
  le site, si une phrase du site reste dans la page, ou si une langue du site n'a pas ses
  textes de l'appli.
- **« Sauvegarde des joueurs »** : la WebView ne télécharge rien, alors le site confie le
  fichier à l'appli (plugin `LeapMultixFiles`, `FilesPlugin.java`), qui ouvre la fenêtre
  « Enregistrer sous » d'Android et écrit dans le fichier choisi, sans autorisation à demander.
  La reprise d'un fichier passe par le sélecteur de fichiers de Capacitor. Avec un site d'avant
  ce plugin, la section est cachée (même script) : le bouton n'y ferait rien. Les profils sont
  aussi gardés par la sauvegarde d'Android (`allowBackup`, dite dans la politique de l'appli ;
  ce qu'elle emporte est écrit dans `res/xml/backup_rules.xml` et `data_extraction_rules.xml`).
- **Voix du téléphone** (plugin `LeapMultixSpeech`, `SpeechPlugin.java`) : la page de l'appli
  n'a pas la synthèse vocale d'un navigateur, alors la « voix de l'appareil » du jeu est ici la
  synthèse vocale d'Android. Le jeu s'en sert quand le joueur décoche « Voix enregistrée », ou
  dans une appli construite sans elle. Une phrase à la fois, chaque appel reçoit une réponse
  (finie, coupée, ou refusée quand la langue manque au téléphone). Le manifeste déclare le
  service vocal (`<queries>`), sans autorisation à demander. Avec un site d'avant ce plugin,
  les textes de l'appli ne promettent pas cette voix (`scripts/app-texts.py`).
- **Adresse de l'appli fixée** (`server` dans `capacitor.config.json` : `https://localhost`) : les
  profils des joueurs sont rangés par adresse ; une autre adresse, et ils sembleraient perdus.
  Ne jamais la changer, y compris lors d'une migration de Capacitor.
- **Aucune clé** dans le dépôt : `*.keystore`, `*.jks`, `local.properties`, `www/`, les APK et
  les AAB sont ignorés.
