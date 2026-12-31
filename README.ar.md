<details>
<summary>هذا المستند متاح أيضًا بلغات أخرى</summary>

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

# LeapMultix لنظام Android

![التكامل المستمر](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![الترخيص: AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ قدّم لي كوب شوكولاتة ساخنة](https://img.shields.io/badge/%E2%98%95_%D9%82%D8%AF%D9%91%D9%85_%D9%84%D9%8A_%D9%83%D9%88%D8%A8_%D8%B4%D9%88%D9%83%D9%88%D9%84%D8%A7%D8%AA%D8%A9_%D8%B3%D8%A7%D8%AE%D9%86%D8%A9-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![شارة Codacy](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![حالة بوابة الجودة](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![تقييم الموثوقية](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![تقييم الأمان](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![تقييم قابلية الصيانة](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![الدين التقني](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![الأخطاء](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![الثغرات الأمنية](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![مؤشرات ضعف الشيفرة](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![الأسطر المكررة (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![أسطر الشيفرة](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

تطبيق Android للعبة [LeapMultix](https://github.com/jls42/leapmultix)، وهي لعبة للحساب الذهني
للأطفال من سن 6 إلى 12 عامًا: جداول الضرب والجمع والطرح والقسمة،
وستة أوضاع للعب وسبع ألعاب مصغرة في وضع الأركيد.

لا يحتوي هذا المستودع على اللعبة. بل يجلب لعبة الويب من مستودعها ويغلّفها باستخدام Capacitor
في تطبيق Android (`org.jls42.leapmultix`).
التطبيق متاح على Google Play، ويمكن أيضًا لعب اللعبة نفسها في المتصفح:
[leapmultix.jls42.org](https://leapmultix.jls42.org).

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="احصل عليه من Google Play" src="https://play.google.com/intl/en_us/badges/static/images/badges/ar_badge_web_generic.png" height="80"></a>

## ما يقدمه التطبيق

- **اللعبة كاملة، دون إنترنت**: الصفحات والصور وصوت لغة الهاتف المسجّل موجودة
  داخل التطبيق.
- **عشر لغات، لكل منها صوتها المسجّل** الذي يقرأ الأسئلة (الفرنسية والإنجليزية والإسبانية
  والبرتغالية والألمانية والإيطالية واليابانية والكورية والعربية والهندية): يثبّت التطبيق صوت
  لغة الهاتف، ويمكن تنزيل الأصوات الأخرى من شاشة «اللغة».
- **بلا إعلانات أو حسابات أو قياس للجمهور**: لا يتصل التطبيق بأي خادم
  من تلقاء نفسه. وحدها التحديثات وتنزيل الأصوات الأخرى تمر عبر Google Play.
- **للهواتف والأجهزة اللوحية**، في الوضع الرأسي أو الأفقي.

## نظرة عامة

<p align="center">
  <img src="store/fiche/captures/ar/telephone/01-accueil.jpg" width="23%" alt="الشاشة الرئيسية: اختيار العملية ووضع اللعب" />
  <img src="store/fiche/captures/ar/telephone/02-quiz-erreur.jpg" width="23%" alt="وضع الاختبار يشرح العملية الحسابية بعد إجابة خاطئة" />
  <img src="store/fiche/captures/ar/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo: قيادة سيارة الكارت في مسار الإجابة الصحيحة" />
  <img src="store/fiche/captures/ar/telephone/03-aventure-menu.jpg" width="23%" alt="وضع المغامرة: عشرة مستويات تُفتح تباعًا" />
</p>
<p align="center">
  <img src="store/fiche/captures/ar/telephone/04-arcade-menu.jpg" width="23%" alt="قائمة الأركيد وألعابها المصغرة السبع" />
  <img src="store/fiche/captures/ar/telephone/06-multipop.jpg" width="23%" alt="MultiPop: لمس الوحش الذي يحمل الإجابة الصحيحة" />
  <img src="store/fiche/captures/ar/telephone/09-decouverte-table.jpg" width="23%" alt="وضع الاستكشاف: جدول وعملياته الحسابية" />
  <img src="store/fiche/captures/ar/telephone/10-defi-question.jpg" width="23%" alt="وضع التحدي: سباق مع الزمن" />
</p>

هذه لقطات شاشة صفحة التطبيق على Google Play، مأخوذة من محتوى التطبيق. وهي متوفرة
بتسع لغات (كل لغات التطبيق ما عدا الهندية)، للهواتف وللأجهزة اللوحية بمقاسي 7 و10 بوصات:
[`store/fiche/captures/`](store/fiche/captures). وتوجد نصوص صفحة التطبيق بجوارها، مرتبة حسب
اللغة: [`store/fiche/`](store/fiche).

## بناء التطبيق

يلزم توفر JDK 21 وSDK Android وbundletool وNode.js وPython 3، مع استنساخ مستودع اللعبة
بجوار هذا المستودع، متضمنًا صوره المُولّدة (`npm run assets:generate` في مستودع اللعبة).

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

يبني البرنامج النصي التطبيق التجريبي انطلاقًا من فرع اللعبة `main` ويثبّته على
الهاتف المتصل. توجد المقاطع الصوتية المسجلة في مستودع خاص: يبني `SANS_VOIX=1`
التطبيق من دونها، وتستخدم اللعبة حينها صوت الهاتف للقراءة.

ترد تفاصيل كل خطوة وإعدادات Android والنشر على Google Play في
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) (بالفرنسية).

## دعم المشروع

**هل يساعد LeapMultix طفلًا على تعلّم جدول الضرب؟** اللعبة مجانية وبلا إعلانات ومفتوحة المصدر، وأعمل عليها في وقت فراغي. إذا كانت مفيدة لكم، في البيت أو في الصف، يمكنكم أن تقدّموا لي كوب شوكولاتة ساخنة: فهذا يشجّعني على الاستمرار.

[![☕ قدّم لي كوب شوكولاتة ساخنة](https://img.shields.io/badge/%E2%98%95_%D9%82%D8%AF%D9%91%D9%85_%D9%84%D9%8A_%D9%83%D9%88%D8%A8_%D8%B4%D9%88%D9%83%D9%88%D9%84%D8%A7%D8%AA%D8%A9_%D8%B3%D8%A7%D8%AE%D9%86%D8%A9-7B3F00?style=for-the-badge)](https://paypal.me/jls)

أنتم تختارون المبلغ، مهما كان صغيرًا. والحديث عن اللعبة مع من حولكم يساعدني بالقدر نفسه. شكرًا!

## الترخيص

الشيفرة والنصوص والصور في هذا المستودع مرخّصة بموجب [AGPL-3.0-or-later](LICENSE)، مثل شيفرة اللعبة ونصوصها وصورها ومؤثراتها الصوتية وفيديوهاتها. وأصوات اللعبة Marie وJane وSulafat منشورة بموجب الرخصة نفسها في مستودع منفصل: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres). ويتضمن تطبيق Google Play أيضًا الصوت الفرنسي Lucie، ولا تشمله هذه الرخصة. أما نسخة F-Droid فلا تحتوي إلا على أصوات حرة.
