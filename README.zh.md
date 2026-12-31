<details>
<summary>本文档还提供其他语言版本</summary>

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

# Android 版 LeapMultix

![持续集成](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![许可证：AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ 请我喝杯热巧克力](https://img.shields.io/badge/%E2%98%95_%E8%AF%B7%E6%88%91%E5%96%9D%E6%9D%AF%E7%83%AD%E5%B7%A7%E5%85%8B%E5%8A%9B-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy 徽章](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![质量门禁状态](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![可靠性评级](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![安全性评级](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![可维护性评级](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![技术债务](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![缺陷](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![漏洞](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![代码异味](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![重复行比例 (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![代码行数](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[LeapMultix](https://github.com/jls42/leapmultix) 的 Android 应用，这是一款面向 6 至 12 岁儿童的心算游戏：
涵盖乘法表、加法、减法和除法，
提供六种游戏模式和七款街机小游戏。

本仓库不包含游戏本身。它从游戏仓库获取网页版游戏，并使用 Capacitor
将其打包为 Android 应用（`org.jls42.leapmultix`）。应用已在 Google Play 上架；也可以通过浏览器游玩同一款游戏：[leapmultix.jls42.org](https://leapmultix.jls42.org)。

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="在 Google Play 上获取" src="https://play.google.com/intl/en_us/badges/static/images/badges/zh-cn_badge_web_generic.png" height="80"></a>

## 应用提供的功能

- **无需联网，即可畅玩全部游戏**：页面、图片和手机语言的录制语音均包含在应用中。
- **十种语言，每种都有录制的语音朗读题目**（法语、英语、西班牙语、葡萄牙语、德语、意大利语、日语、韩语、阿拉伯语和印地语）：应用会安装手机语言的语音，其他语言的语音可在“语言”界面下载。
- **无广告、无需账户、不收集访问统计**：应用本身不会连接任何服务器。
  只有更新和下载其他语言的语音通过 Google Play 进行。
- **支持手机和平板电脑**，可竖屏或横屏使用。

## 预览

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="首页：选择运算类型和游戏模式" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="答题模式会在答错后讲解计算过程" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo：驾驶卡丁车驶入正确答案所在的车道" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="冒险模式：依次解锁十个关卡" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="街机菜单及其七款小游戏" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop：点击标有正确答案的怪物" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="探索模式：一张运算表及其算式" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="挑战模式：与时间赛跑" />
</p>

这些是 Google Play 商店页面使用的截图，截取自应用实际内容。截图提供
除印地语以外的应用全部九种语言版本，适用于手机以及 7 英寸和 10 英寸平板电脑：
[`store/fiche/captures/`](store/fiche/captures)。商店页面的文案位于相邻目录中，按
语言分类：[`store/fiche/`](store/fiche)。

## 构建应用

需要 JDK 21、Android SDK、bundletool、Node.js 和 Python 3，并将游戏仓库克隆到
本仓库旁边，同时生成游戏所需的图片（游戏仓库中的 `npm run assets:generate`）。

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

该脚本会使用游戏的 `main` 分支构建测试版应用，并将其安装到
已连接的手机上。录制的语音片段存放在私有仓库中：`SANS_VOIX=1`
会在不包含这些语音的情况下构建应用，此时游戏会使用手机的语音进行朗读。

各个步骤、Android 设置以及 Google Play 发布流程均在
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) 中说明（法语）。

## 支持本项目

**LeapMultix 帮助孩子学会了乘法表吗？** 这款游戏免费、无广告、开源，是我利用业余时间制作的。如果它在家里或课堂上对您有帮助，可以请我喝一杯热巧克力，这会鼓励我继续做下去。

[![☕ 请我喝杯热巧克力](https://img.shields.io/badge/%E2%98%95_%E8%AF%B7%E6%88%91%E5%96%9D%E6%9D%AF%E7%83%AD%E5%B7%A7%E5%85%8B%E5%8A%9B-7B3F00?style=for-the-badge)](https://paypal.me/jls)

金额由您决定，再少也没关系。把这款游戏介绍给身边的人，同样是对我的帮助。谢谢！

## 许可证

本仓库的代码、文本和图片采用 [AGPL-3.0-or-later](LICENSE) 许可证，与游戏的代码、文本、图片、音效和视频所用的许可证相同。游戏的语音 Marie、Jane 和 Sulafat 以相同的许可证发布在单独的仓库中：[leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres)。Google Play 版应用还包含法语语音 Lucie，本许可证不涵盖该语音。F-Droid 版只包含自由许可的语音。
