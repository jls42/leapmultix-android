<details>
<summary>Este documento também está disponível em outros idiomas</summary>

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

# LeapMultix para Android

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![Licença: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Oferecer um chocolate quente](https://img.shields.io/badge/%E2%98%95_Oferecer_um_chocolate_quente-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Selo Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Estado do Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Classificação de confiabilidade](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Classificação de segurança](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Classificação de manutenibilidade](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Dívida técnica](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Vulnerabilidades](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Linhas duplicadas (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Linhas de código](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

O aplicativo Android do [LeapMultix](https://github.com/jls42/leapmultix), um jogo de cálculo mental
para crianças de 6 a 12 anos: tabuadas de multiplicação, adição, subtração e divisão,
seis modos de jogo e sete minijogos de Arcade.

Este repositório não contém o jogo. Ele obtém o jogo web do seu repositório e o empacota com Capacitor
em um aplicativo Android (`org.jls42.leapmultix`).
O aplicativo está disponível no Google Play; o mesmo jogo também pode ser jogado em um
navegador: [leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Disponível no Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/pt-br_badge_web_generic.png" height="80"></a>

## O que o aplicativo oferece

- **O jogo completo, sem Internet**: as páginas, as imagens e a voz do idioma do
  celular estão no aplicativo.
- **Dez idiomas, cada um com sua voz gravada**, que lê as perguntas (francês, inglês, espanhol,
  português, alemão, italiano, japonês, coreano, árabe e hindi): o aplicativo instala a voz do
  idioma do celular, e as outras podem ser baixadas na tela “Idioma”.
- **Sem publicidade, sem conta e sem medição de audiência**: o aplicativo não contata nenhum servidor
  por conta própria. Apenas as atualizações e o download das outras vozes passam pelo Google Play.
- **Celular e tablet**, na vertical ou na horizontal.

## Prévia

<p align="center">
  <img src="store/fiche/captures/pt/telephone/01-accueil.jpg" width="23%" alt="A tela inicial: escolha da operação e do modo de jogo" />
  <img src="store/fiche/captures/pt/telephone/02-quiz-erreur.jpg" width="23%" alt="O Quiz explica o cálculo após um erro" />
  <img src="store/fiche/captures/pt/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: conduzir o kart pela faixa da resposta correta" />
  <img src="store/fiche/captures/pt/telephone/03-aventure-menu.jpg" width="23%" alt="A Aventura: dez níveis para desbloquear um após o outro" />
</p>
<p align="center">
  <img src="store/fiche/captures/pt/telephone/04-arcade-menu.jpg" width="23%" alt="O menu Arcade e seus sete minijogos" />
  <img src="store/fiche/captures/pt/telephone/06-multipop.jpg" width="23%" alt="MultiPop: tocar no monstro que mostra a resposta correta" />
  <img src="store/fiche/captures/pt/telephone/09-decouverte-table.jpg" width="23%" alt="A Descoberta: uma tabuada e seus cálculos" />
  <img src="store/fiche/captures/pt/telephone/10-defi-question.jpg" width="23%" alt="O Desafio: uma corrida contra o relógio" />
</p>

Estas são as capturas de tela da página no Google Play, feitas a partir do conteúdo do aplicativo. Elas estão disponíveis
em nove idiomas (todos os do aplicativo, exceto o hindi), para celular e tablets de 7 e
10 polegadas:
[`store/fiche/captures/`](store/fiche/captures). Os textos da página estão ao lado, por
idioma: [`store/fiche/`](store/fiche).

## Compilar o aplicativo

São necessários o JDK 21, o SDK Android, bundletool, Node.js e Python 3, além do repositório do jogo clonado
ao lado deste, com suas imagens geradas (`npm run assets:generate` no repositório do jogo).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

O script compila o aplicativo de teste a partir da branch `main` do jogo e o instala no
celular conectado. Os clipes de voz gravada estão em um repositório privado: `SANS_VOIX=1`
compila o aplicativo sem eles, e o jogo passa a ler com a voz do celular.

Cada etapa, as configurações do Android e a publicação no Google Play estão descritas em
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (em francês).

## Apoiar o projeto

**O LeapMultix ajuda uma criança a aprender a tabuada?** O jogo é gratuito, sem publicidade e de código aberto, e faço-o no meu tempo livre. Se vos for útil, em casa ou na sala de aula, podem oferecer-me um chocolate quente: dá-me ânimo para continuar.

[![☕ Oferecer um chocolate quente](https://img.shields.io/badge/%E2%98%95_Oferecer_um_chocolate_quente-7B3F00?style=for-the-badge)](https://paypal.me/jls)

O valor é à vossa escolha, por mais pequeno que seja. E falar do jogo à vossa volta ajuda-me igualmente. Obrigado!

## Licença

O código, os textos e as imagens deste repositório estão sob a licença [AGPL-3.0-or-later](LICENSE), como os do jogo, os seus efeitos sonoros e os seus vídeos. As vozes Marie, Jane e Sulafat do jogo estão publicadas sob a mesma licença num repositório à parte: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). A aplicação do Google Play inclui também a voz francesa Lucie: esta licença não a abrange. A variante F-Droid só contém vozes livres.
