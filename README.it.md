<details>
<summary>Questo documento è disponibile anche in altre lingue</summary>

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

# LeapMultix per Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licenza: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Offrimi una cioccolata calda](https://img.shields.io/badge/%E2%98%95_Offrimi_una_cioccolata_calda-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Badge Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Stato del Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Valutazione dell'affidabilità](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Valutazione della sicurezza](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Valutazione della manutenibilità](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Debito tecnico](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bug](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Vulnerabilità](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Righe duplicate (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Righe di codice](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

L'app Android di [LeapMultix](https://github.com/jls42/leapmultix), un gioco di calcolo mentale
per bambini dai 6 ai 12 anni: tabelline, addizione, sottrazione e divisione,
sei modalità di gioco e sette minigiochi Arcade.

Questo repository non contiene il gioco. Prende il gioco web dal suo repository e lo integra con Capacitor
in un'app Android (`org.jls42.leapmultix`).
L'app è disponibile su Google Play; lo stesso gioco si può giocare anche in un browser:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Disponibile su Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/it_badge_web_generic.png" height="80"></a>

## Cosa offre l'app

- **Tutto il gioco, senza Internet**: le pagine, le immagini e la voce della lingua del
  telefono sono nell'app.
- **Dieci lingue, ognuna con la sua voce registrata**, che legge le domande (francese, inglese,
  spagnolo, portoghese, tedesco, italiano, giapponese, coreano, arabo e hindi): l'app installa la
  voce della lingua del telefono, le altre si scaricano dalla schermata «Lingua».
- **Nessuna pubblicità, nessun account, nessuna misurazione del pubblico**: l'app non contatta alcun server
  autonomamente. Solo gli aggiornamenti e il download delle altre voci passano da Google Play.
- **Telefono e tablet**, in verticale o in orizzontale.

## Anteprima

<p align="center">
  <img src="store/fiche/captures/it/telephone/01-accueil.jpg" width="23%" alt="La schermata iniziale: scelta dell'operazione e della modalità di gioco" />
  <img src="store/fiche/captures/it/telephone/02-quiz-erreur.jpg" width="23%" alt="Il Quiz spiega il calcolo dopo un errore" />
  <img src="store/fiche/captures/it/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: guidare il kart nella corsia della risposta corretta" />
  <img src="store/fiche/captures/it/telephone/03-aventure-menu.jpg" width="23%" alt="L'Avventura: dieci livelli da sbloccare uno dopo l'altro" />
</p>
<p align="center">
  <img src="store/fiche/captures/it/telephone/04-arcade-menu.jpg" width="23%" alt="Il menu Arcade e i suoi sette minigiochi" />
  <img src="store/fiche/captures/it/telephone/06-multipop.jpg" width="23%" alt="MultiPop: toccare il mostro che mostra la risposta corretta" />
  <img src="store/fiche/captures/it/telephone/09-decouverte-table.jpg" width="23%" alt="La Scoperta: una tabellina e i suoi calcoli" />
  <img src="store/fiche/captures/it/telephone/10-defi-question.jpg" width="23%" alt="La Sfida: una corsa contro il tempo" />
</p>

Queste sono le schermate della scheda Google Play, acquisite dai contenuti dell'app. Sono disponibili
in nove lingue (tutte quelle dell'app tranne l'hindi), per telefono e per tablet da 7 e
10 pollici:
[`store/fiche/captures/`](store/fiche/captures). I testi della scheda si trovano accanto, suddivisi per
lingua: [`store/fiche/`](store/fiche).

## Compilare l'app

Servono JDK 21, SDK Android, bundletool, Node.js e Python 3, e il repository del gioco clonato
accanto a questo, con le sue immagini generate (`npm run assets:generate` nel repository del gioco).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Lo script compila l'app di prova a partire dal branch `main` del gioco e la installa sul
telefono collegato. Le clip della voce registrata si trovano in un repository privato: `SANS_VOIX=1`
compila l'app senza di esse, e il gioco legge quindi con la voce del telefono.

Ogni passaggio, le impostazioni di Android e la pubblicazione su Google Play sono descritti in
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (in francese).

## Sostenere il progetto

**LeapMultix aiuta un bambino a imparare le tabelline?** Il gioco è gratuito, senza pubblicità e open source, e lo sviluppo nel mio tempo libero. Se vi è utile, a casa o in classe, potete offrirmi una cioccolata calda: mi incoraggia a continuare.

[![☕ Offrimi una cioccolata calda](https://img.shields.io/badge/%E2%98%95_Offrimi_una_cioccolata_calda-7B3F00?style=for-the-badge)](https://paypal.me/jls)

L'importo lo scegliete voi, anche piccolissimo. E parlare del gioco intorno a voi mi aiuta altrettanto. Grazie!

## Licenza

Il codice, i testi e le immagini di questo repository sono distribuiti con licenza [AGPL-3.0-or-later](LICENSE), come quelli del gioco, i suoi effetti sonori e i suoi video. Le voci Marie, Jane e Sulafat del gioco sono pubblicate con la stessa licenza in un repository separato: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). L'app di Google Play include anche la voce francese Lucie: questa licenza non la copre. La variante F-Droid contiene solo voci libere.
