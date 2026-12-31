<details>
<summary>Este documento también está disponible en otros idiomas</summary>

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
![Licencia: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ Invitar a un chocolate caliente](https://img.shields.io/badge/%E2%98%95_Invitar_a_un_chocolate_caliente-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Insignia de Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![Estado del control de calidad](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Calificación de fiabilidad](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Calificación de seguridad](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Calificación de mantenibilidad](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Deuda técnica](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Vulnerabilidades](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Líneas duplicadas (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![Líneas de código](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

La aplicación Android de [LeapMultix](https://github.com/jls42/leapmultix), un juego de cálculo mental
para niños de 6 a 12 años: tablas de multiplicar, suma, resta y división,
seis modos de juego y siete minijuegos de Arcade.

Este repositorio no contiene el juego. Toma el juego web de su repositorio y lo empaqueta con Capacitor
en una aplicación Android (`org.jls42.leapmultix`).
La aplicación está disponible en Google Play; el mismo juego también se puede jugar en un
navegador: [leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Disponible en Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/es_badge_web_generic.png" height="80"></a>

## Qué ofrece la aplicación

- **Todo el juego, sin Internet**: las páginas, las imágenes y la voz del idioma del
  teléfono están en la aplicación.
- **Diez idiomas, cada uno con su voz grabada**, que lee las preguntas (francés, inglés, español,
  portugués, alemán, italiano, japonés, coreano, árabe e hindi): la aplicación instala la voz del
  idioma del teléfono, y las demás se descargan desde la pantalla «Idioma».
- **Sin publicidad, cuentas ni medición de audiencia**: la aplicación no contacta con ningún servidor
  por sí misma. Solo las actualizaciones y la descarga de las demás voces pasan por Google Play.
- **Teléfono y tableta**, en vertical o en horizontal.

## Vista previa

<p align="center">
  <img src="store/fiche/captures/es/telephone/01-accueil.jpg" width="23%" alt="La pantalla de inicio: elección de la operación y del modo de juego" />
  <img src="store/fiche/captures/es/telephone/02-quiz-erreur.jpg" width="23%" alt="El Quiz explica el cálculo después de un error" />
  <img src="store/fiche/captures/es/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: conducir el kart por el carril de la respuesta correcta" />
  <img src="store/fiche/captures/es/telephone/03-aventure-menu.jpg" width="23%" alt="La Aventura: diez niveles que se desbloquean uno tras otro" />
</p>
<p align="center">
  <img src="store/fiche/captures/es/telephone/04-arcade-menu.jpg" width="23%" alt="El menú Arcade y sus siete minijuegos" />
  <img src="store/fiche/captures/es/telephone/06-multipop.jpg" width="23%" alt="MultiPop: tocar el monstruo que lleva la respuesta correcta" />
  <img src="store/fiche/captures/es/telephone/09-decouverte-table.jpg" width="23%" alt="El Descubrimiento: una tabla y sus cálculos" />
  <img src="store/fiche/captures/es/telephone/10-defi-question.jpg" width="23%" alt="El Desafío: una carrera contrarreloj" />
</p>

Estas son las capturas de la ficha de Google Play, tomadas del contenido de la aplicación. Están disponibles
en nueve idiomas (todos los de la aplicación salvo el hindi), para teléfonos y tabletas de 7 y
10 pulgadas:
[`store/fiche/captures/`](store/fiche/captures). Los textos de la ficha se encuentran al lado, por
idioma: [`store/fiche/`](store/fiche).

## Compilar la aplicación

Se necesitan el JDK 21, el SDK Android, bundletool, Node.js y Python 3, y el repositorio del juego clonado
junto a este, con sus imágenes generadas (`npm run assets:generate` en el repositorio del juego).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

El script compila la aplicación de prueba a partir de la rama `main` del juego y la instala en el
teléfono conectado. Los clips de la voz grabada están en un repositorio privado: `SANS_VOIX=1`
compila la aplicación sin ellos, y el juego utiliza entonces la voz del teléfono para leer.

Cada paso, los ajustes de Android y la publicación en Google Play se describen en
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (en francés).

## Apoyar el proyecto

**¿LeapMultix ayuda a un niño a aprender las tablas?** El juego es gratuito, sin publicidad y de código abierto, y lo hago en mi tiempo libre. Si os resulta útil, en casa o en clase, podéis invitarme a un chocolate caliente: me anima a seguir.

[![☕ Invitar a un chocolate caliente](https://img.shields.io/badge/%E2%98%95_Invitar_a_un_chocolate_caliente-7B3F00?style=for-the-badge)](https://paypal.me/jls)

Vosotros elegís la cantidad, por pequeña que sea. Y hablar del juego a vuestro alrededor me ayuda igual de bien. ¡Gracias!

## Licencia

El código, los textos y las imágenes de este repositorio están bajo la licencia [AGPL-3.0-or-later](LICENSE), como los del juego, sus efectos de sonido y sus vídeos. Las voces Marie, Jane y Sulafat del juego se publican bajo la misma licencia en un repositorio aparte: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). La aplicación de Google Play incluye también la voz francesa Lucie: esta licencia no la cubre. La variante F-Droid solo contiene voces libres.
