<details>
<summary>Ce document est également disponible dans d'autres langues</summary>

- [Français](./README.md)
- [English](./README.en.md)
- [Español](./README.es.md)
- [Português](./README.pt.md)
- [Deutsch](./README.de.md)
- [中文](./README.zh.md)
- [हिन्दी](./README.hi.md)
- [العربية](./README.ar.md)
- [Italiano](./README.it.md)
- [Svenska](./README.sv.md)
- [Polski](./README.pl.md)
- [Nederlands](./README.nl.md)
- [Română](./README.ro.md)
- [日本語](./README.ja.md)
- [한국어](./README.ko.md)

</details>

# LeapMultix pour Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licence : AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Offrir un chocolat chaud](https://img.shields.io/badge/%E2%98%95_Offrir_un_chocolat_chaud-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Technical Debt](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Lines of Code](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

L'appli Android de [LeapMultix](https://github.com/jls42/leapmultix), un jeu de calcul mental
pour les enfants de 6 à 12 ans : tables de multiplication, addition, soustraction et division,
six modes de jeu et sept mini-jeux d'Arcade.

Ce dépôt ne contient pas le jeu. Il prend le jeu web dans son dépôt et l'emballe avec Capacitor
dans une appli Android (`org.jls42.leapmultix`).
L'appli est disponible sur Google Play ; le même jeu se joue aussi dans un navigateur :
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Disponible sur Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/fr_badge_web_generic.png" height="80"></a>

## Ce que l'appli apporte

- **Tout le jeu, sans Internet** : les pages, les images et la voix de la langue du
  téléphone sont dans l'appli.
- **Dix langues, chacune avec sa voix enregistrée** qui lit les questions (français, anglais,
  espagnol, portugais, allemand, italien, japonais, coréen, arabe et hindi) : l'appli installe la
  voix de la langue du téléphone, les autres se téléchargent depuis l'écran « Langue ».
- **Ni publicité, ni compte, ni mesure d'audience** : l'appli ne contacte aucun serveur
  elle-même. Seuls la mise à jour et le téléchargement des autres voix passent par Google Play.
- **Téléphone et tablette**, tenus droits ou tournés.

## Aperçu

<p align="center">
  <img src="store/fiche/captures/fr/telephone/01-accueil.jpg" width="23%" alt="L'accueil : choix de l'opération et du mode de jeu" />
  <img src="store/fiche/captures/fr/telephone/02-quiz-erreur.jpg" width="23%" alt="Le Quiz explique le calcul après une erreur" />
  <img src="store/fiche/captures/fr/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo : conduire le kart dans la voie de la bonne réponse" />
  <img src="store/fiche/captures/fr/telephone/03-aventure-menu.jpg" width="23%" alt="L'Aventure : dix niveaux à ouvrir l'un après l'autre" />
</p>
<p align="center">
  <img src="store/fiche/captures/fr/telephone/04-arcade-menu.jpg" width="23%" alt="Le menu Arcade et ses sept mini-jeux" />
  <img src="store/fiche/captures/fr/telephone/06-multipop.jpg" width="23%" alt="MultiPop : toucher le monstre qui porte la bonne réponse" />
  <img src="store/fiche/captures/fr/telephone/09-decouverte-table.jpg" width="23%" alt="La Découverte : une table et ses calculs" />
  <img src="store/fiche/captures/fr/telephone/10-defi-question.jpg" width="23%" alt="Le Défi : une course contre la montre" />
</p>

Ce sont les captures de la fiche Google Play, prises sur le contenu de l'appli. Elles existent
en neuf langues (toutes celles de l'appli sauf le hindi), pour téléphone et pour tablettes de
7 et 10 pouces :
[`store/fiche/captures/`](store/fiche/captures). Les textes de la fiche sont à côté, par
langue : [`store/fiche/`](store/fiche).

## Construire l'appli

Il faut le JDK 21, le SDK Android, bundletool, Node.js et Python 3, et le dépôt du jeu cloné à
côté de celui-ci, avec ses images générées (`npm run assets:generate` dans le dépôt du jeu).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Le script construit l'appli d'essai à partir de la branche `main` du jeu et l'installe sur le
téléphone branché. Les clips de la voix enregistrée sont dans un dépôt privé : `SANS_VOIX=1`
construit l'appli sans eux, et le jeu lit alors avec la voix du téléphone.

Chaque étape, les réglages d'Android et la publication sur Google Play sont décrits dans
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (en français).

## Soutenir le projet

**LeapMultix aide un enfant à apprendre ses tables ?** Le jeu est gratuit, sans pub et open
source, et je le fais sur mon temps libre. S'il vous rend service, à la maison ou en classe, vous
pouvez m'offrir un chocolat chaud : ça m'encourage à continuer.

[![☕ Offrir un chocolat chaud](https://img.shields.io/badge/%E2%98%95_Offrir_un_chocolat_chaud-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Vous choisissez le montant, même tout petit. Et parler du jeu autour de vous m'aide tout autant.
Merci !

## Licence

Le code, les textes et les images de ce dépôt sont sous [AGPL-3.0-or-later](LICENSE), comme ceux du
jeu, ses bruitages et ses vidéos. Les voix Marie, Jane et Sulafat du jeu sont publiées sous la même licence dans un dépôt à part :
[leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). L'appli de Google Play
embarque aussi la voix française Lucie : cette licence ne la couvre pas. La variante F-Droid ne
contient que des voix libres.
