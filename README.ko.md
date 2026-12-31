<details>
<summary>이 문서는 다른 언어로도 제공됩니다</summary>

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

# Android용 LeapMultix

![지속적 통합](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![라이선스: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ 핫초코 한 잔 사주기](https://img.shields.io/badge/%E2%98%95_%ED%95%AB%EC%B4%88%EC%BD%94_%ED%95%9C_%EC%9E%94_%EC%82%AC%EC%A3%BC%EA%B8%B0-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy 배지](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![품질 기준 충족 상태](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![신뢰성 등급](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![보안 등급](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![유지보수성 등급](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![기술 부채](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![버그](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![취약점](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![코드 악취](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![중복 줄 (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![코드 줄 수](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

6~12세 어린이를 위한 암산 게임인 [LeapMultix](https://github.com/jls42/leapmultix)의 Android 앱입니다.
곱셈구구, 덧셈, 뺄셈, 나눗셈을 연습할 수 있으며,
여섯 가지 게임 모드와 일곱 가지 아케이드 미니 게임을 제공합니다.

이 저장소에는 게임이 포함되어 있지 않습니다. 게임 저장소에서 웹 게임을 가져와 Capacitor로 감싸
Android 앱(`org.jls42.leapmultix`)으로 만듭니다.
앱은 Google Play에서 받을 수 있습니다. 같은 게임을 브라우저에서도 즐길 수 있습니다:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Google Play에서 다운로드" src="https://play.google.com/intl/en_us/badges/static/images/badges/ko_badge_web_generic.png" height="80"></a>

## 앱의 장점

- **인터넷 없이 즐기는 모든 게임**: 페이지, 이미지, 휴대폰 언어의 녹음된 음성이 모두
  앱에 들어 있습니다.
- **10개 언어를 지원하며, 언어마다 질문을 읽어 주는 녹음된 목소리**가 있습니다(프랑스어, 영어,
  스페인어, 포르투갈어, 독일어, 이탈리아어, 일본어, 한국어, 아랍어, 힌디어). 앱은 휴대폰 언어의
  목소리를 설치하고, 다른 언어의 목소리는 '언어' 화면에서 내려받을 수 있습니다.
- **광고, 계정, 이용 통계 수집 없음**: 앱 자체에서는 어떤 서버에도
  접속하지 않습니다. 업데이트와 다른 언어 목소리 내려받기만 Google Play를 통해 이루어집니다.
- **휴대전화와 태블릿 지원**: 세로와 가로 방향 모두 사용할 수 있습니다.

## 미리 보기

<p align="center">
  <img src="store/fiche/captures/ko/telephone/01-accueil.jpg" width="23%" alt="시작 화면: 연산과 게임 모드 선택" />
  <img src="store/fiche/captures/ko/telephone/02-quiz-erreur.jpg" width="23%" alt="퀴즈: 오답을 선택하면 계산 과정을 설명" />
  <img src="store/fiche/captures/ko/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: 정답이 있는 차선으로 카트 운전" />
  <img src="store/fiche/captures/ko/telephone/03-aventure-menu.jpg" width="23%" alt="모험: 차례로 잠금 해제하는 열 개의 단계" />
</p>
<p align="center">
  <img src="store/fiche/captures/ko/telephone/04-arcade-menu.jpg" width="23%" alt="아케이드 메뉴와 일곱 가지 미니 게임" />
  <img src="store/fiche/captures/ko/telephone/06-multipop.jpg" width="23%" alt="MultiPop: 정답을 들고 있는 몬스터 터치" />
  <img src="store/fiche/captures/ko/telephone/09-decouverte-table.jpg" width="23%" alt="탐구: 구구단과 계산식" />
  <img src="store/fiche/captures/ko/telephone/10-defi-question.jpg" width="23%" alt="도전: 시간과의 경주" />
</p>

앱의 실제 화면을 촬영한 Google Play 스토어 페이지용 스크린샷입니다. 힌디어를 제외한 앱의 9개 언어로
휴대전화와 7인치 및 10인치 태블릿용 스크린샷이 제공됩니다:
[`store/fiche/captures/`](store/fiche/captures). 스토어 페이지 문구도 같은 위치에 언어별로
정리되어 있습니다: [`store/fiche/`](store/fiche).

## 앱 빌드

JDK 21, Android SDK, bundletool, Node.js, Python 3가 필요합니다. 또한 이 저장소 옆에
게임 저장소를 복제하고 이미지를 생성해 두어야 합니다(게임 저장소의 `npm run assets:generate`).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

이 스크립트는 게임의 `main` 브랜치에서 테스트용 앱을 빌드한 뒤 연결된
휴대전화에 설치합니다. 녹음된 음성 파일은 비공개 저장소에 있습니다. `SANS_VOIX=1`은
음성 파일 없이 앱을 빌드하며, 이 경우 게임은 휴대전화의 음성으로 질문을 읽어 줍니다.

각 단계와 Android 설정, Google Play 출시 절차는
[DEVELOPPEMENT.md](DEVELOPPEMENT.md)에 프랑스어로 설명되어 있습니다.

## 프로젝트 후원하기

**LeapMultix가 아이의 구구단 공부에 도움이 되고 있나요?** 이 게임은 무료이고 광고가 없는 오픈 소스이며, 제가 여가 시간에 만들고 있습니다. 집이나 교실에서 도움이 되었다면 핫초코 한 잔을 사주실 수 있습니다. 계속해 나가는 데 큰 힘이 됩니다.

[![☕ 핫초코 한 잔 사주기](https://img.shields.io/badge/%E2%98%95_%ED%95%AB%EC%B4%88%EC%BD%94_%ED%95%9C_%EC%9E%94_%EC%82%AC%EC%A3%BC%EA%B8%B0-7B3F00?style=for-the-badge)](https://paypal.me/jls)

금액은 아무리 적어도 괜찮으니 자유롭게 정해 주세요. 주변에 게임을 알려 주시는 것도 똑같이 큰 도움이 됩니다. 감사합니다!

## 라이선스

이 저장소의 코드, 텍스트, 이미지는 게임의 것(효과음과 동영상 포함)과 동일하게 [AGPL-3.0-or-later](LICENSE)를 따릅니다. 게임의 음성 Marie, Jane, Sulafat은 별도의 저장소 [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres)에서 같은 라이선스로 공개되어 있습니다. Google Play 앱에는 프랑스어 음성 Lucie도 포함되어 있으며, 여기에는 이 라이선스가 적용되지 않습니다. F-Droid 버전에는 자유 음성만 들어 있습니다.
