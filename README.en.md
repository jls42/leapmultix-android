<details>
<summary>This document is also available in other languages</summary>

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

# LeapMultix for Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![License: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Buy me a hot chocolate](https://img.shields.io/badge/%E2%98%95_Buy_me_a_hot_chocolate-7B3F00)](https://paypal.me/jls)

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

The Android app for [LeapMultix](https://github.com/jls42/leapmultix), a mental arithmetic game
for children aged 6 to 12: multiplication tables, addition, subtraction and division,
six game modes and seven Arcade mini-games.

This repository does not contain the game. It takes the web game from its repository and packages it with Capacitor
as an Android app (`org.jls42.leapmultix`).
The app is available on Google Play; the same game can also be played in a browser:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Get it on Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" height="80"></a>

## What the app offers

- **The entire game, without Internet access**: the pages, images and the voice of the phone's
  language are included in the app.
- **Ten languages, each with its recorded voice** that reads the questions aloud (French, English,
  Spanish, Portuguese, German, Italian, Japanese, Korean, Arabic and Hindi): the app installs the
  voice of your phone's language, and the others can be downloaded from the “Language” screen.
- **No ads, accounts or analytics**: the app itself does not contact any
  servers. Only updates and downloading the other voices go through Google Play.
- **Phone and tablet**, in portrait or landscape orientation.

## Preview

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="The home screen: choosing an operation and game mode" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="Quiz explains the calculation after a mistake" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: drive the kart into the lane with the correct answer" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="Adventure: ten levels to unlock one after another" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="The Arcade menu and its seven mini-games" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop: tap the monster carrying the correct answer" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="Discovery: a multiplication table and its calculations" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="Challenge: a race against the clock" />
</p>

These are the screenshots for the Google Play listing, taken from the app's content. They are available
in nine languages (all of the app's languages except Hindi), for phones and 7- and 10-inch tablets:
[`store/fiche/captures/`](store/fiche/captures). The listing text is alongside them, organized by
language: [`store/fiche/`](store/fiche).

## Building the app

You need JDK 21, the Android SDK, bundletool, Node.js and Python 3, with the game's repository cloned
alongside this one, including its generated images (`npm run assets:generate` in the game's repository).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

The script builds the test app from the game's `main` branch and installs it on the
connected phone. The recorded voice clips are in a private repository: `SANS_VOIX=1`
builds the app without them, and the game then reads aloud using the phone's voice.

Each step, the Android settings and publication on Google Play are described in
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (in French).

## Support the project

**Is LeapMultix helping a child learn their times tables?** The game is free, ad-free and open
source, and I make it in my spare time. If it's useful to you, at home or in the classroom, you can
buy me a hot chocolate: it encourages me to keep going.

[![☕ Buy me a hot chocolate](https://img.shields.io/badge/%E2%98%95_Buy_me_a_hot_chocolate-7B3F00?style=for-the-badge)](https://paypal.me/jls)

You choose the amount, however small. And telling people around you about the game helps me just as
much. Thank you!

## License

The code, text and images in this repository are licensed under [AGPL-3.0-or-later](LICENSE), like those of the game, its sound effects and its videos. The game's Marie, Jane and Sulafat voices are published under the same license in a separate repository: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). The Google Play app also includes the game's French voice Lucie: this license does not cover it. The F-Droid variant contains only free voices.
