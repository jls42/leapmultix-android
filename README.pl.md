<details>
<summary>Ten dokument jest również dostępny w innych językach</summary>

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

# LeapMultix na Androida

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licencja: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Postaw mi gorącą czekoladę](https://img.shields.io/badge/%E2%98%95_Postaw_mi_gor%C4%85c%C4%85_czekolad%C4%99-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Odznaka Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Status bramki jakości](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Ocena niezawodności](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Ocena bezpieczeństwa](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Ocena łatwości utrzymania](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Dług techniczny](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Błędy](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Podatności](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Zduplikowane wiersze (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Wiersze kodu](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

Aplikacja [LeapMultix](https://github.com/jls42/leapmultix) na Androida, gra do ćwiczenia liczenia w pamięci
dla dzieci w wieku od 6 do 12 lat: tabliczka mnożenia, dodawanie, odejmowanie i dzielenie,
sześć trybów gry i siedem minigier Arcade.

To repozytorium nie zawiera gry. Pobiera grę internetową z jej repozytorium i pakuje ją za pomocą Capacitor
w aplikację na Androida (`org.jls42.leapmultix`).
Aplikacja jest dostępna w Google Play; w tę samą grę można też grać w przeglądarce:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Pobierz z Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/pl_badge_web_generic.png" height="80"></a>

## Co oferuje aplikacja

- **Cała gra bez Internetu**: strony, obrazy i nagrany głos w języku telefonu
  znajdują się w aplikacji.
- **Dziesięć języków, każdy z własnym nagranym głosem**, który odczytuje pytania (francuski,
  angielski, hiszpański, portugalski, niemiecki, włoski, japoński, koreański, arabski i hindi):
  aplikacja instaluje głos w języku telefonu, a pozostałe można pobrać na ekranie „Język”.
- **Bez reklam, konta i pomiaru oglądalności**: sama aplikacja nie łączy się z żadnym
  serwerem. Jedynie aktualizacje i pobieranie pozostałych głosów odbywają się za pośrednictwem Google Play.
- **Telefon i tablet**, w orientacji pionowej lub poziomej.

## Podgląd

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="Ekran główny: wybór działania i trybu gry" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="Quiz wyjaśnia obliczenie po błędnej odpowiedzi" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: kieruj gokartem na pas z poprawną odpowiedzią" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="Przygoda: dziesięć poziomów odblokowywanych po kolei" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="Menu Arcade i jego siedem minigier" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop: dotknij potwora z poprawną odpowiedzią" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="Odkrywanie: tabliczka i jej działania" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="Wyzwanie: wyścig z czasem" />
</p>

To zrzuty ekranu ze strony aplikacji w Google Play, przedstawiające zawartość aplikacji. Są dostępne
w dziewięciu językach (wszystkich językach aplikacji poza hindi), dla telefonów oraz tabletów
o przekątnej 7 i 10 cali:
[`store/fiche/captures/`](store/fiche/captures). Teksty ze strony aplikacji znajdują się obok, według
języka: [`store/fiche/`](store/fiche).

## Budowanie aplikacji

Potrzebne są JDK 21, SDK Android, bundletool, Node.js i Python 3 oraz repozytorium gry sklonowane
obok tego repozytorium, z wygenerowanymi obrazami (`npm run assets:generate` w repozytorium gry).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

Skrypt buduje aplikację testową na podstawie gałęzi `main` gry i instaluje ją na
podłączonym telefonie. Nagrania głosu znajdują się w prywatnym repozytorium: `SANS_VOIX=1`
buduje aplikację bez nich, a gra odczytuje wtedy tekst za pomocą głosu telefonu.

Każdy krok, ustawienia Androida i publikacja w Google Play są opisane w
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (w języku francuskim).

## Wesprzyj projekt

**Czy LeapMultix pomaga dziecku w nauce tabliczki mnożenia?** Gra jest darmowa, bez reklam i ma otwarty kod źródłowy, a tworzę ją w wolnym czasie. Jeśli przydaje się w domu lub w klasie, możecie postawić mi gorącą czekoladę: to zachęca mnie do dalszej pracy.

[![☕ Postaw mi gorącą czekoladę](https://img.shields.io/badge/%E2%98%95_Postaw_mi_gor%C4%85c%C4%85_czekolad%C4%99-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Kwotę wybieracie sami, nawet najmniejszą. A opowiadanie o grze innym pomaga mi tak samo. Dziękuję!

## Licencja

Kod, teksty i obrazy w tym repozytorium są objęte licencją [AGPL-3.0-or-later](LICENSE), tak jak te z gry, jej efekty dźwiękowe i filmy. Głosy Marie, Jane i Sulafat z gry są opublikowane na tej samej licencji w osobnym repozytorium: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). Aplikacja z Google Play zawiera także francuski głos Lucie: ta licencja go nie obejmuje. Wariant F-Droid zawiera tylko wolne głosy.
