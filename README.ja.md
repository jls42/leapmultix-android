<details>
<summary>このドキュメントは他の言語でもご覧いただけます</summary>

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

# Android 向け LeapMultix

![継続的インテグレーション](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![ライセンス：AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ ホットチョコレートをごちそうする](https://img.shields.io/badge/%E2%98%95_%E3%83%9B%E3%83%83%E3%83%88%E3%83%81%E3%83%A7%E3%82%B3%E3%83%AC%E3%83%BC%E3%83%88%E3%82%92%E3%81%94%E3%81%A1%E3%81%9D%E3%81%86%E3%81%99%E3%82%8B-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy バッジ](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![品質ゲートの状態](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![信頼性評価](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![セキュリティ評価](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![保守性評価](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![技術的負債](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![バグ](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![脆弱性](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![コードの問題箇所](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![重複行数（%）](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![コード行数](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[LeapMultix](https://github.com/jls42/leapmultix) の Android アプリです。6～12歳の子ども向けの暗算ゲームで、
九九、足し算、引き算、割り算を学べます。
6つのゲームモードと7つのアーケードミニゲームを楽しめます。

このリポジトリにはゲーム本体は含まれていません。ゲームのリポジトリからウェブ版を取得し、Capacitor を使って
Android アプリ（`org.jls42.leapmultix`）にパッケージ化します。アプリは Google Play で公開中です。同じゲームはブラウザーでも遊べます：[leapmultix.jls42.org](https://leapmultix.jls42.org)。

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="Google Play で手に入れよう" src="https://play.google.com/intl/en_us/badges/static/images/badges/ja_badge_web_generic.png" height="80"></a>

## アプリの特長

- **インターネットなしでゲーム全体を楽しめます**：ページ、画像、スマートフォンの言語の録音音声はすべてアプリに含まれています。
- **10の言語に対応し、それぞれに問題を読み上げる録音音声があります**（フランス語、英語、スペイン語、ポルトガル語、ドイツ語、イタリア語、日本語、韓国語、アラビア語、ヒンディー語）。スマートフォンの言語の音声が最初に入り、ほかの言語の音声は「ことば」画面からダウンロードできます。
- **広告、アカウント、アクセス解析はありません**：アプリ自体がサーバーに接続することは
  ありません。更新とほかの言語の音声のダウンロードのみ Google Play を通じて行われます。
- **スマートフォンとタブレットに対応**し、縦向きでも横向きでも使えます。

## プレビュー

<p align="center">
  <img src="store/fiche/captures/ja/telephone/01-accueil.jpg" width="23%" alt="ホーム画面：計算の種類とゲームモードを選択" />
  <img src="store/fiche/captures/ja/telephone/02-quiz-erreur.jpg" width="23%" alt="クイズでは間違えた後に計算の解説を表示" />
  <img src="store/fiche/captures/ja/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo：正しい答えのレーンへカートを操作" />
  <img src="store/fiche/captures/ja/telephone/03-aventure-menu.jpg" width="23%" alt="アドベンチャー：順番に解放する10のレベル" />
</p>
<p align="center">
  <img src="store/fiche/captures/ja/telephone/04-arcade-menu.jpg" width="23%" alt="アーケードメニューと7つのミニゲーム" />
  <img src="store/fiche/captures/ja/telephone/06-multipop.jpg" width="23%" alt="MultiPop：正しい答えを持つモンスターをタップ" />
  <img src="store/fiche/captures/ja/telephone/09-decouverte-table.jpg" width="23%" alt="発見モード：計算表と計算式" />
  <img src="store/fiche/captures/ja/telephone/10-defi-question.jpg" width="23%" alt="チャレンジ：時間との勝負" />
</p>

これらは、アプリの内容を撮影した Google Play 掲載ページ用のスクリーンショットです。
ヒンディー語を除くアプリの9言語で、スマートフォンと7インチ・10インチのタブレット向けに用意しています：
[`store/fiche/captures/`](store/fiche/captures)。掲載ページの文章も同じ場所に言語別で
用意しています：[`store/fiche/`](store/fiche)。

## アプリのビルド

JDK 21、Android SDK、bundletool、Node.js、Python 3 が必要です。また、このリポジトリと
同じ親ディレクトリにゲームのリポジトリをクローンし、画像を生成しておく必要があります（ゲームのリポジトリ内の `npm run assets:generate`）。

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

スクリプトはゲームの `main` ブランチからテスト用アプリをビルドし、
接続されたスマートフォンにインストールします。録音音声のクリップは非公開リポジトリにあります。`SANS_VOIX=1` は
録音音声を含めずにアプリをビルドし、その場合はスマートフォンの音声でゲームを読み上げます。

各手順、Android の設定、Google Play での公開については、
[DEVELOPPEMENT.md](DEVELOPPEMENT.md)（フランス語）に記載しています。

## プロジェクトを応援する

**LeapMultix はお子さんの九九の練習に役立っていますか？** このゲームは無料・広告なし・オープンソースで、空いた時間に作っています。ご家庭や教室でお役に立っていたら、ホットチョコレートを一杯ごちそうしていただけると、続けていく励みになります。

[![☕ ホットチョコレートをごちそうする](https://img.shields.io/badge/%E2%98%95_%E3%83%9B%E3%83%83%E3%83%88%E3%83%81%E3%83%A7%E3%82%B3%E3%83%AC%E3%83%BC%E3%83%88%E3%82%92%E3%81%94%E3%81%A1%E3%81%9D%E3%81%86%E3%81%99%E3%82%8B-7B3F00?style=for-the-badge)](https://paypal.me/jls)

金額は自由に選べます。少額でもかまいません。まわりの方にこのゲームを紹介していただくことも、同じくらい助けになります。ありがとうございます！

## ライセンス

このリポジトリのコード、テキスト、画像は、ゲームのもの（効果音と動画を含む）と同じく [AGPL-3.0-or-later](LICENSE) です。ゲームの音声 Marie、Jane、Sulafat は、別のリポジトリ [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres) で同じライセンスの下で公開されています。Google Play 版のアプリにはフランス語の音声 Lucie も含まれますが、これはこのライセンスの対象外です。F-Droid 版には自由な音声だけが含まれます。
