<details>
<summary>यह दस्तावेज़ अन्य भाषाओं में भी उपलब्ध है</summary>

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

# Android के लिए LeapMultix

![CI](https://img.shields.io/github/actions/workflow/status/jls42/leapmultix-android/ci.yml?branch=main)
![लाइसेंस : AGPL v3](https://img.shields.io/badge/License-AGPL_v3-blue.svg)
[![☕ एक हॉट चॉकलेट पिलाएँ](https://img.shields.io/badge/%E2%98%95_%E0%A4%8F%E0%A4%95_%E0%A4%B9%E0%A5%89%E0%A4%9F_%E0%A4%9A%E0%A5%89%E0%A4%95%E0%A4%B2%E0%A5%87%E0%A4%9F_%E0%A4%AA%E0%A4%BF%E0%A4%B2%E0%A4%BE%E0%A4%8F%E0%A4%81-7B3F00)](https://paypal.me/jls)

[![CodeFactor](https://www.codefactor.io/repository/github/jls42/leapmultix-android/badge)](https://www.codefactor.io/repository/github/jls42/leapmultix-android)
[![Codacy बैज](https://app.codacy.com/project/badge/Grade/c1406a10bcbd426ba3d3d5b4a586313b)](https://app.codacy.com/gh/jls42/leapmultix-android/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)
[![गुणवत्ता जाँच की स्थिति](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![विश्वसनीयता रेटिंग](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![सुरक्षा रेटिंग](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![रखरखाव की सुगमता की रेटिंग](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![तकनीकी ऋण](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[![त्रुटियाँ](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=bugs)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![सुरक्षा कमज़ोरियाँ](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![कोड की खामियाँ](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![दोहराई गई पंक्तियाँ (%)](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)
[![कोड की पंक्तियाँ](https://sonarcloud.io/api/project_badges/measure?project=jls42_leapmultix-android&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=jls42_leapmultix-android)

[LeapMultix](https://github.com/jls42/leapmultix) का Android ऐप, जो 6 से 12 वर्ष के बच्चों के लिए
मन में गणना करने का खेल है : गुणा के पहाड़े, जोड़, घटाव और भाग,
खेलने के छह मोड और आर्केड के सात छोटे खेल।

इस रिपॉज़िटरी में खेल मौजूद नहीं है। यह वेब खेल को उसकी रिपॉज़िटरी से लेकर Capacitor की मदद से
Android ऐप (`org.jls42.leapmultix`) में पैक करती है।
ऐप Google Play पर उपलब्ध है ; यही खेल ब्राउज़र में भी खेला जा सकता है :
[leapmultix.jls42.org](https://leapmultix.jls42.org)।

<a href="https://play.google.com/store/apps/details?id=org.jls42.leapmultix"><img alt="इसे Google Play पर पाएं" src="https://play.google.com/intl/en_us/badges/static/images/badges/hi_badge_web_generic.png" height="80"></a>

## ऐप की सुविधाएँ

- **पूरा खेल, बिना इंटरनेट के** : पृष्ठ, चित्र और फ़ोन की भाषा की रिकॉर्ड की गई
  आवाज़ ऐप में ही मौजूद हैं।
- **दस भाषाएँ, हर भाषा में रिकॉर्ड की गई आवाज़**, जो प्रश्न पढ़ती है (फ़्रेंच, अंग्रेज़ी, स्पैनिश,
  पुर्तगाली, जर्मन, इतालवी, जापानी, कोरियाई, अरबी और हिंदी) : ऐप फ़ोन की भाषा की आवाज़ इंस्टॉल
  करता है; बाकी भाषाओं की आवाज़ “भाषा” स्क्रीन से डाउनलोड की जा सकती है।
- **न विज्ञापन, न खाता, न उपयोग के आँकड़ों का संग्रह** : ऐप स्वयं किसी सर्वर से
  संपर्क नहीं करता। केवल अपडेट और बाकी भाषाओं की आवाज़ का डाउनलोड Google Play के माध्यम से होते हैं।
- **फ़ोन और टैबलेट**, खड़ी या आड़ी स्थिति में।

## एक झलक

<p align="center">
  <img src="store/fiche/captures/en/telephone/01-accueil.jpg" width="23%" alt="मुख्य पृष्ठ : गणितीय संक्रिया और खेल के मोड का चयन" />
  <img src="store/fiche/captures/en/telephone/02-quiz-erreur.jpg" width="23%" alt="प्रश्नोत्तरी में गलती होने पर गणना समझाई जाती है" />
  <img src="store/fiche/captures/en/telephone/13-multiturbo.jpg" width="23%" alt="MultiTurbo : कार्ट को सही उत्तर वाली लेन में चलाएँ" />
  <img src="store/fiche/captures/en/telephone/03-aventure-menu.jpg" width="23%" alt="रोमांच : एक के बाद एक खोलने के लिए दस स्तर" />
</p>
<p align="center">
  <img src="store/fiche/captures/en/telephone/04-arcade-menu.jpg" width="23%" alt="आर्केड मेनू और उसके सात छोटे खेल" />
  <img src="store/fiche/captures/en/telephone/06-multipop.jpg" width="23%" alt="MultiPop : सही उत्तर वाले राक्षस को छुएँ" />
  <img src="store/fiche/captures/en/telephone/09-decouverte-table.jpg" width="23%" alt="खोज : एक पहाड़ा और उसकी गणनाएँ" />
  <img src="store/fiche/captures/en/telephone/10-defi-question.jpg" width="23%" alt="चुनौती : समय के विरुद्ध दौड़" />
</p>

ये Google Play के स्टोर पेज के स्क्रीनशॉट हैं, जो ऐप की सामग्री से लिए गए हैं। ये
हिंदी को छोड़कर ऐप की नौ भाषाओं में, फ़ोन तथा 7 और 10 इंच के टैबलेट के लिए उपलब्ध हैं :
[`store/fiche/captures/`](store/fiche/captures)। स्टोर पेज के पाठ भी पास में ही, भाषा के अनुसार
रखे गए हैं : [`store/fiche/`](store/fiche)।

## ऐप बनाना

इसके लिए JDK 21, Android SDK, bundletool, Node.js और Python 3 चाहिए, साथ ही खेल की रिपॉज़िटरी
इसके बगल में क्लोन की हुई होनी चाहिए और उसके चित्र जनरेट किए हुए होने चाहिए (खेल की रिपॉज़िटरी में `npm run assets:generate`)।

```bash
git clone https://github.com/jls42/leapmultix.git
git clone https://github.com/jls42/leapmultix-android.git
cd leapmultix-android
npm ci
SANS_VOIX=1 scripts/build-aab.sh main
```

स्क्रिप्ट खेल की `main` शाखा से परीक्षण ऐप बनाती है और उसे
जुड़े हुए फ़ोन पर इंस्टॉल करती है। रिकॉर्ड की गई आवाज़ के क्लिप एक निजी रिपॉज़िटरी में हैं : `SANS_VOIX=1`
उनके बिना ऐप बनाता है, और तब खेल फ़ोन की आवाज़ से पढ़ता है।

हर चरण, Android की सेटिंग और Google Play पर प्रकाशन का विवरण
[DEVELOPPEMENT.md](DEVELOPPEMENT.md) में दिया गया है (फ़्रेंच में)।

## प्रोजेक्ट का समर्थन करें

**क्या LeapMultix किसी बच्चे को पहाड़े सीखने में मदद कर रहा है?** यह खेल मुफ़्त, बिना विज्ञापन और ओपन सोर्स है, और मैं इसे अपने खाली समय में बनाता हूँ। अगर यह घर पर या कक्षा में आपके काम आता है, तो आप मुझे एक हॉट चॉकलेट पिला सकते हैं: इससे मुझे आगे बढ़ने का हौसला मिलता है।

[![☕ एक हॉट चॉकलेट पिलाएँ](https://img.shields.io/badge/%E2%98%95_%E0%A4%8F%E0%A4%95_%E0%A4%B9%E0%A5%89%E0%A4%9F_%E0%A4%9A%E0%A5%89%E0%A4%95%E0%A4%B2%E0%A5%87%E0%A4%9F_%E0%A4%AA%E0%A4%BF%E0%A4%B2%E0%A4%BE%E0%A4%8F%E0%A4%81-7B3F00?style=for-the-badge)](https://paypal.me/jls)

राशि आप चुनते हैं, चाहे कितनी भी छोटी हो। और अपने आसपास के लोगों को इस खेल के बारे में बताना भी मेरी उतनी ही मदद करता है। धन्यवाद!

## लाइसेंस

इस repository का code, टेक्स्ट और चित्र [AGPL-3.0-or-later](LICENSE) के अंतर्गत हैं, खेल के code, टेक्स्ट, चित्रों, ध्वनि प्रभावों और वीडियो के समान। खेल की Marie, Jane और Sulafat आवाज़ें इसी license के अंतर्गत एक अलग repository में प्रकाशित हैं: [leapmultix-voix-libres](https://github.com/jls42/leapmultix-voix-libres)। Google Play वाले ऐप में फ़्रेंच आवाज़ Lucie भी शामिल है: यह license उस पर लागू नहीं होता। F-Droid वाले संस्करण में केवल मुक्त आवाज़ें हैं।
