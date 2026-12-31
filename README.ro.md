<details>
<summary>Acest document este disponibil și în alte limbi</summary>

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

# LeapMultix pentru Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licență: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Oferă-mi o ciocolată caldă](https://img.shields.io/badge/%E2%98%95_Ofer%C4%83--mi_o_ciocolat%C4%83_cald%C4%83-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Insignă Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Starea pragului de calitate](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Evaluarea fiabilității](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Evaluarea securității](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Evaluarea ușurinței de întreținere](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Datorie tehnică](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Buguri](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Vulnerabilități](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Linii duplicate (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Linii de cod](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

Aplicația Android pentru [LeapMultix](https://github.com/jls42/leapmultix), un joc de calcul mintal
pentru copiii între 6 și 12 ani: tabla înmulțirii, adunare, scădere și împărțire,
șase moduri de joc și șapte minijocuri Arcade.

Acest depozit nu conține jocul. Preia jocul web din depozitul său și îl împachetează cu Capacitor
într-o aplicație Android (`org.jls42.leapmultix`).
Aplicația este disponibilă pe Google Play; același joc poate fi jucat și într-un browser:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Disponibil pe Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/ro_badge_web_generic.png" height="80"></a>

## Ce oferă aplicația

- **Întregul joc, fără Internet**: paginile, imaginile și vocea înregistrată în limba
  telefonului sunt incluse în aplicație.
- **Zece limbi, fiecare cu vocea ei înregistrată**, care citește întrebările (franceză, engleză,
  spaniolă, portugheză, germană, italiană, japoneză, coreeană, arabă și hindi): aplicația instalează
  vocea limbii telefonului, iar celelalte se descarcă din ecranul „Limbă”.
- **Fără reclame, cont sau monitorizarea utilizării**: aplicația nu contactează niciun server
  din proprie inițiativă. Doar actualizarea și descărcarea celorlalte voci se fac prin Google Play.
- **Telefon și tabletă**, în orientare portret sau peisaj.

## Prezentare

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="Ecranul principal: alegerea operației și a modului de joc" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="Quizul explică calculul după o greșeală" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: condu kartul pe banda cu răspunsul corect" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="Aventura: zece niveluri de deblocat unul după altul" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="Meniul Arcade și cele șapte minijocuri ale sale" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop: atinge monstrul care poartă răspunsul corect" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="Descoperirea: o tablă a înmulțirii și calculele sale" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="Provocarea: o cursă contra cronometru" />
</p>

Acestea sunt capturile de ecran de pe pagina Google Play, realizate din conținutul aplicației. Sunt disponibile
în nouă limbi (toate limbile aplicației, cu excepția limbii hindi), pentru telefon și pentru
tablete de 7 și 10 inchi:
[`store/fiche/captures/`](store/fiche/captures). Textele paginii se află alături, grupate pe
limbi: [`store/fiche/`](store/fiche).

## Compilarea aplicației

Sunt necesare JDK 21, SDK Android, bundletool, Node.js și Python 3, precum și depozitul jocului clonat
lângă acesta, cu imaginile generate (`npm run assets:generate` în depozitul jocului).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Scriptul compilează aplicația de test pornind de la ramura `main` a jocului și o instalează pe
telefonul conectat. Fragmentele audio ale vocii înregistrate se află într-un depozit privat: `SANS_VOIX=1`
compilează aplicația fără ele, iar jocul citește atunci cu vocea telefonului.

Fiecare etapă, setările Android și publicarea pe Google Play sunt descrise în
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (în franceză).

## Susține proiectul

**LeapMultix ajută un copil să învețe tabla înmulțirii?** Jocul este gratuit, fără reclame și open source, iar eu îl dezvolt în timpul liber. Dacă vă este de folos, acasă sau la clasă, îmi puteți oferi o ciocolată caldă: mă încurajează să continui.

[![☕ Oferă-mi o ciocolată caldă](https://img.shields.io/badge/%E2%98%95_Ofer%C4%83--mi_o_ciocolat%C4%83_cald%C4%83-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Voi alegeți suma, oricât de mică. Iar dacă vorbiți despre joc celor din jur, mă ajutați la fel de mult. Mulțumesc!

## Licență

Codul, textele și imaginile din acest depozit sunt licențiate sub [AGPL-3.0-or-later](LICENSE), la fel ca cele ale jocului, efectele sale sonore și videoclipurile sale. Vocile Marie, Jane și Sulafat din joc sunt publicate sub aceeași licență într-un depozit separat: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). Aplicația din Google Play include și vocea franceză Lucie: această licență nu o acoperă. Varianta F-Droid conține numai voci libere.
