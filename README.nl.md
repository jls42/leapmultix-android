<details>
<summary>Dit document is ook beschikbaar in andere talen</summary>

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

# LeapMultix voor Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licentie: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Trakteer op warme chocolademelk](https://img.shields.io/badge/%E2%98%95_Trakteer_op_warme_chocolademelk-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Betrouwbaarheidsbeoordeling](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Beveiligingsbeoordeling](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Onderhoudbaarheidsbeoordeling](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Technische schuld](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Kwetsbaarheden](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Dubbele regels (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Regels code](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

De Android-app van [LeapMultix](https://github.com/jls42/leapmultix), een hoofdrekenspel
voor kinderen van 6 tot 12 jaar: tafels van vermenigvuldiging, optellen, aftrekken en delen,
zes spelmodi en zeven Arcade-minigames.

Deze repository bevat het spel niet. Hij haalt het webspel uit de bijbehorende repository en verpakt het met Capacitor
in een Android-app (`org.jls42.leapmultix`).
De app is beschikbaar op Google Play; je kunt hetzelfde spel ook in een browser spelen:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Ontdek het op Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/nl_badge_web_generic.png" height="80"></a>

## Wat de app biedt

- **Het volledige spel, zonder internet**: de pagina's, afbeeldingen en de opgenomen stem van de
  taal van de telefoon zitten in de app.
- **Tien talen, elk met een eigen opgenomen stem** die de vragen voorleest (Frans, Engels, Spaans,
  Portugees, Duits, Italiaans, Japans, Koreaans, Arabisch en Hindi): de app installeert de stem van
  de taal van de telefoon, de andere kun je downloaden via het scherm ‘Taal’.
- **Geen advertenties, account of bezoekersstatistieken**: de app maakt zelf geen verbinding met
  servers. Alleen updates en het downloaden van de andere stemmen verlopen via Google Play.
- **Telefoon en tablet**, in staande of liggende stand.

## Voorbeeld

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="Het beginscherm: keuze van de rekenbewerking en de spelmodus" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="De Quiz legt de berekening uit na een fout" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: stuur de kart naar de rijstrook met het juiste antwoord" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="Het Avontuur: tien niveaus om een voor een vrij te spelen" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="Het Arcade-menu en zijn zeven minigames" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop: tik op het monster met het juiste antwoord" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="Ontdekken: een tafel en de bijbehorende sommen" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="De Uitdaging: een race tegen de klok" />
</p>

Dit zijn de screenshots voor de Google Play-winkelvermelding, gemaakt van de inhoud van de app. Ze zijn beschikbaar
in negen talen (alle talen van de app behalve Hindi), voor telefoons en tablets van 7 en 10 inch:
[`store/fiche/captures/`](store/fiche/captures). De teksten van de winkelvermelding staan ernaast, per
taal: [`store/fiche/`](store/fiche).

## De app bouwen

Je hebt JDK 21, de Android SDK, bundletool, Node.js en Python 3 nodig, en de repository van het spel moet
naast deze repository gekloond zijn, met de gegenereerde afbeeldingen (`npm run assets:generate` in de repository van het spel).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Het script bouwt de testapp op basis van de branch `main` van het spel en installeert deze op de
aangesloten telefoon. De opgenomen spraakfragmenten staan in een privérepository: `SANS_VOIX=1`
bouwt de app zonder deze fragmenten, waarna het spel de stem van de telefoon gebruikt om voor te lezen.

Elke stap, de Android-instellingen en de publicatie op Google Play worden beschreven in
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (in het Frans).

## Het project steunen

**Helpt LeapMultix een kind bij het leren van de tafels?** Het spel is gratis, reclamevrij en open source, en ik maak het in mijn vrije tijd. Als jullie er iets aan hebben, thuis of in de klas, kunnen jullie me trakteren op warme chocolademelk: dat moedigt me aan om door te gaan.

[![☕ Trakteer op warme chocolademelk](https://img.shields.io/badge/%E2%98%95_Trakteer_op_warme_chocolademelk-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Jullie kiezen het bedrag, hoe klein ook. En anderen over het spel vertellen helpt me net zo goed. Bedankt!

## Licentie

De code, teksten en afbeeldingen in deze repository vallen onder [AGPL-3.0-or-later](LICENSE), net als die van het spel, de geluidseffecten en de video's ervan. De stemmen Marie, Jane en Sulafat uit het spel zijn onder dezelfde licentie gepubliceerd in een aparte repository: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). De app op Google Play bevat ook de Franse stem Lucie: deze licentie geldt daar niet voor. De F-Droid-variant bevat alleen vrije stemmen.
