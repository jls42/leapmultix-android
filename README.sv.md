<details>
<summary>Det här dokumentet finns även på andra språk</summary>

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

# LeapMultix för Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licens: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Bjud på en varm choklad](https://img.shields.io/badge/%E2%98%95_Bjud_p%C3%A5_en_varm_choklad-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy-märke](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Status för kvalitetsgrind](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Tillförlitlighetsbetyg](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Säkerhetsbetyg](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Underhållbarhetsbetyg](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Teknisk skuld](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Buggar](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Sårbarheter](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Duplicerade rader (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Kodrader](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

Android-appen för [LeapMultix](https://github.com/jls42/leapmultix), ett huvudräkningsspel
för barn mellan 6 och 12 år: multiplikationstabeller, addition, subtraktion och division,
sex spellägen och sju minispel i Arcade.

Det här repot innehåller inte spelet. Det hämtar webbspelet från dess repo och paketerar det med Capacitor
som en Android-app (`org.jls42.leapmultix`).
Appen finns på Google Play; samma spel går också att spela i en webbläsare:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Ladda ned på Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/sv_badge_web_generic.png" height="80"></a>

## Vad appen erbjuder

- **Hela spelet, utan internet**: sidorna, bilderna och den inspelade rösten för
  telefonens språk finns i appen.
- **Tio språk, vart och ett med sin inspelade röst** som läser upp frågorna (franska, engelska,
  spanska, portugisiska, tyska, italienska, japanska, koreanska, arabiska och hindi): appen
  installerar rösten för telefonens språk, de andra laddas ned från skärmen ”Språk”.
- **Ingen reklam, inget konto och ingen användningsstatistik**: appen kontaktar ingen server
  på egen hand. Endast uppdateringar och nedladdningen av de andra rösterna går via Google Play.
- **Mobil och surfplatta**, i stående eller liggande läge.

## Förhandsvisning

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="Startskärmen: val av räknesätt och spelläge" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="Quiz förklarar uträkningen efter ett felaktigt svar" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: kör gokarten i körfältet med rätt svar" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="Äventyret: tio nivåer att låsa upp en efter en" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="Arcade-menyn och dess sju minispel" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop: tryck på monstret med rätt svar" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="Upptäck: en tabell och dess uträkningar" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="Utmaningen: en kamp mot klockan" />
</p>

Det här är skärmbilderna från butikssidan på Google Play, tagna från appens innehåll. De finns
på nio språk (alla appens språk utom hindi), för mobiler och surfplattor på 7 och 10 tum:
[`store/fiche/captures/`](store/fiche/captures). Texterna för butikssidan finns intill, uppdelade efter
språk: [`store/fiche/`](store/fiche).

## Bygga appen

Du behöver JDK 21, Android SDK, bundletool, Node.js och Python 3 samt spelets repo klonat
bredvid det här repot, med dess genererade bilder (`npm run assets:generate` i spelets repo).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Skriptet bygger testappen från spelets gren `main` och installerar den på den
anslutna mobilen. Klippen med den inspelade rösten finns i ett privat repo: `SANS_VOIX=1`
bygger appen utan dem, och spelet läser då upp texten med mobilens röst.

Alla steg, Android-inställningarna och publiceringen på Google Play beskrivs i
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (på franska).

## Stöd projektet

**Hjälper LeapMultix ett barn att lära sig multiplikationstabellerna?** Spelet är gratis, reklamfritt och öppen källkod, och jag gör det på min fritid. Om ni har nytta av det, hemma eller i klassrummet, kan ni bjuda mig på en varm choklad: det uppmuntrar mig att fortsätta.

[![☕ Bjud på en varm choklad](https://img.shields.io/badge/%E2%98%95_Bjud_p%C3%A5_en_varm_choklad-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Ni väljer beloppet, hur litet det än är. Och att berätta om spelet för andra hjälper mig precis lika mycket. Tack!

## Licens

Koden, texterna och bilderna i det här repot är licensierade under [AGPL-3.0-or-later](LICENSE), precis som spelets, dess ljudeffekter och dess videor. Spelets röster Marie, Jane och Sulafat är publicerade under samma licens i ett separat repo: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). Appen på Google Play innehåller även den franska rösten Lucie: den omfattas inte av denna licens. F-Droid-varianten innehåller bara fria röster.
