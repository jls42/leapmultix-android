<details>
<summary>Dieses Dokument ist auch in anderen Sprachen verfügbar</summary>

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

# LeapMultix für Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Lizenz: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Eine heiße Schokolade spendieren](https://img.shields.io/badge/%E2%98%95_Eine_hei%C3%9Fe_Schokolade_spendieren-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Zuverlässigkeitsbewertung](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Sicherheitsbewertung](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Wartbarkeitsbewertung](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Technische Schulden](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Sicherheitslücken](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Duplizierte Zeilen (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Codezeilen](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

Die Android-App von [LeapMultix](https://github.com/jls42/leapmultix), einem Kopfrechenspiel
für Kinder von 6 bis 12 Jahren: Einmaleins, Addition, Subtraktion und Division,
sechs Spielmodi und sieben Arcade-Minispiele.

Dieses Repository enthält das Spiel nicht. Es übernimmt das Webspiel aus dessen Repository und verpackt es mit Capacitor
in einer Android-App (`org.jls42.leapmultix`).
Die App ist bei Google Play erhältlich; dasselbe Spiel lässt sich auch im Browser spielen:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Jetzt bei Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/de_badge_web_generic.png" height="80"></a>

## Was die App bietet

- **Das gesamte Spiel, ohne Internet**: Die Seiten, Bilder und die Stimme der Sprache des
  Handys sind in der App enthalten.
- **Zehn Sprachen, jede mit eigener aufgenommener Stimme**, die die Fragen vorliest (Französisch,
  Englisch, Spanisch, Portugiesisch, Deutsch, Italienisch, Japanisch, Koreanisch, Arabisch und
  Hindi): Die App installiert die Stimme der Sprache des Handys, die anderen lassen sich im
  Bildschirm „Sprache“ herunterladen.
- **Keine Werbung, kein Konto, keine Nutzungsanalyse**: Die App selbst kontaktiert keine Server.
  Nur Updates und das Herunterladen der anderen Stimmen laufen über Google Play.
- **Smartphone und Tablet**, im Hoch- oder Querformat.

## Vorschau

<p align="center">
  <img src="store/fiche/captures/de/telephone/01-accueil.jpg" width="23%" alt="Die Startseite: Rechenart und Spielmodus auswählen" />
  <img src="store/fiche/captures/de/telephone/02-quiz-erreur.jpg" width="23%" alt="Das Quiz erklärt die Rechnung nach einem Fehler" />
  <img src="store/fiche/captures/de/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: das Kart auf die Spur mit der richtigen Antwort lenken" />
  <img src="store/fiche/captures/de/telephone/03-aventure-menu.jpg" width="23%" alt="Das Abenteuer: zehn Level nacheinander freischalten" />
</p>
<p align="center">
  <img src="store/fiche/captures/de/telephone/04-arcade-menu.jpg" width="23%" alt="Das Arcade-Menü mit seinen sieben Minispielen" />
  <img src="store/fiche/captures/de/telephone/06-multipop.jpg" width="23%" alt="MultiPop: das Monster mit der richtigen Antwort antippen" />
  <img src="store/fiche/captures/de/telephone/09-decouverte-table.jpg" width="23%" alt="Der Entdeckungsmodus: eine Einmaleinsreihe und ihre Rechenaufgaben" />
  <img src="store/fiche/captures/de/telephone/10-defi-question.jpg" width="23%" alt="Die Herausforderung: ein Wettlauf gegen die Zeit" />
</p>

Dies sind die Screenshots des Google-Play-Eintrags, aufgenommen mit den Inhalten der App. Sie sind
in neun Sprachen (allen Sprachen der App außer Hindi) für Smartphones sowie für Tablets mit
7 und 10 Zoll verfügbar:
[`store/fiche/captures/`](store/fiche/captures). Die Texte des Store-Eintrags liegen daneben, nach
Sprache geordnet: [`store/fiche/`](store/fiche).

## Die App bauen

Benötigt werden JDK 21, das Android SDK, bundletool, Node.js und Python 3 sowie das Repository des Spiels, das
neben dieses Repository geklont sein muss, einschließlich seiner generierten Bilder (`npm run assets:generate` im Repository des Spiels).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Das Skript baut die Test-App aus dem Branch `main` des Spiels und installiert sie auf dem
angeschlossenen Smartphone. Die Sprachaufnahmen liegen in einem privaten Repository: `SANS_VOIX=1`
baut die App ohne sie, und das Spiel verwendet dann die Sprachausgabe des Smartphones.

Die einzelnen Schritte, die Android-Einstellungen und die Veröffentlichung auf Google Play sind in
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) beschrieben (auf Französisch).

## Das Projekt unterstützen

**Hilft LeapMultix einem Kind beim Lernen des Einmaleins?** Das Spiel ist kostenlos, werbefrei und quelloffen, und ich entwickle es in meiner Freizeit. Wenn es Ihnen zu Hause oder im Unterricht nützlich ist, können Sie mir eine heiße Schokolade spendieren: Das motiviert mich, weiterzumachen.

[![☕ Eine heiße Schokolade spendieren](https://img.shields.io/badge/%E2%98%95_Eine_hei%C3%9Fe_Schokolade_spendieren-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Den Betrag bestimmen Sie selbst, auch ein ganz kleiner zählt. Und wenn Sie anderen von dem Spiel erzählen, hilft mir das genauso. Danke!

## Lizenz

Der Code, die Texte und die Bilder in diesem Repository stehen unter [AGPL-3.0-or-later](LICENSE), wie die des Spiels, seine Soundeffekte und seine Videos. Die Stimmen Marie, Jane und Sulafat des Spiels sind unter derselben Lizenz in einem eigenen Repository veröffentlicht: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). Die App bei Google Play enthält außerdem die französische Stimme Lucie: Diese Lizenz deckt sie nicht ab. Die F-Droid-Variante enthält nur freie Stimmen.
