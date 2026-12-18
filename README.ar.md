<div dir="rtl">

<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="أيقونة واجهة ساعة Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa، تميمة MozTW، على معصمك.</strong><br />
  واجهة ساعة لنظام Wear OS مبنية باستخدام Watch Face Format، للساعات الدائرية والمربعة.
</p>

<p align="center">
  <a href="LICENSE"><img alt="License: MIT" src="https://img.shields.io/badge/license-MIT-blue" /></a>
  <img alt="Wear OS 4+" src="https://img.shields.io/badge/Wear%20OS-4%2B-4285f4" />
  <img alt="Watch Face Format v1" src="https://img.shields.io/badge/Watch%20Face%20Format-v1-34a853" />
  <img alt="Round and square" src="https://img.shields.io/badge/shapes-round%20%7C%20square-e66000" />
  <a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img alt="Google Play" src="https://img.shields.io/badge/Google%20Play-download-01875f" /></a>
</p>

<p align="center">
  <a href="README.md">English</a> ·
  <a href="README.zh-Hans.md">简体中文</a> ·
  <a href="README.zh-Hant.md">繁體中文</a> ·
  <a href="README.ja.md">日本語</a> ·
  <a href="README.ko.md">한국어</a> ·
  <a href="README.es.md">Español</a> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <strong>العربية</strong>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="لافتة Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) هي تميمة MozTW، مجتمع Mozilla في تايوان. تطوّر Mozilla منتجات مثل متصفح Firefox وبرنامج البريد Thunderbird. الرسوم من إعداد ECBp وTatit وIndigo وIrvin (CC BY-NC-SA).

---

## لقطات الشاشة

التُقطت على محاكي Wear OS 4.

| | الوضع التفاعلي | الوضع المحيطي |
| --- | :---: | :---: |
| دائرية | <img src="screenshot/wff_round.png" alt="دائرية · الوضع التفاعلي" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="دائرية · الوضع المحيطي" width="220" /> |
| مربعة | <img src="screenshot/wff_square.png" alt="مربعة · الوضع التفاعلي" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="مربعة · الوضع المحيطي" width="220" /> |

## المزايا

- **الوقت بنظام 24 ساعة** مع ظل ناعم.
- **مستوى البطارية** في الزاوية السفلية اليمنى.
- **تخطيطان دائري ومربع**: تختار الساعة التخطيط المناسب لشاشتها.
- **الوضع المحيطي**: رسم بالأبيض والأسود بنقاط متناثرة يُبقي معظم الشاشة داكنًا.
- **لا شيفرة تعمل على الساعة**: مكتوبة بتنسيق Watch Face Format ويرسمها النظام، مما يوفّر البطارية.

## التنزيل

متاحة على Google Play للساعات التي تعمل بنظام Wear OS 4 أو أحدث.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="احصل عليها من Google Play" /></a>

## المتطلبات

- ساعة تعمل بنظام **Wear OS 4** (API 33) أو أحدث.
- للبناء: **Android Studio** مع Android SDK 36 وJDK 17 أو أحدث (يمكن استخدام JDK المضمَّن في Android Studio).

## البناء والتثبيت

1. انسخ المستودع.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. افتح المشروع في Android Studio.
3. وصّل ساعتك بإحدى هذه الطرق:
   - USB
   - تصحيح الأخطاء عبر Wi-Fi (**الإعدادات ← خيارات المطوّرين** على الساعة)
   - البلوتوث، باستخدام السكربت [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. ثبّت الوحدة `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   لتشغيلها من Android Studio بدلًا من ذلك، افتح إعداد التشغيل الخاص بـ `wear` واضبط **Launch Options → Launch** على **Nothing**، لأن واجهة الساعة لا تحتوي على Activity.
5. على الساعة، المس واجهة الساعة الحالية مع الاستمرار، ثم اختر **Foxmosa MozTW**.

## التحقق من واجهة الساعة

يفحص البناء ملفات XML لواجهة الساعة باستخدام [أداة التحقق من Watch Face Format](https://github.com/google/watchface) من Google. يفشل البناء إذا كان أحد الملفات غير صالح.

```sh
./gradlew test                    # يشغّل التحقق أيضًا
./gradlew :wear:validateWatchFace # التحقق فقط
```

يُحفظ التقرير في `wear/build/reports/wff-validation/report.txt`.

## بنية المشروع

| المسار | الوصف |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | تخطيط واجهة الساعة الدائرية |
| `wear/src/main/res/raw/watchface_rect.xml` | تخطيط واجهة الساعة المربعة |
| `wear/src/main/res/xml/watch_face_shapes.xml` | يختار التخطيط حسب شكل الشاشة |
| `wear/src/main/res/drawable-nodpi/` | الخلفيات وصورة المعاينة |
| `app/` | تطبيق مرافق للهاتف (مؤقت) |
| `tools/wff-validator/` | أداة Google للتحقق من Watch Face Format، يستخدمها البناء |

## الترخيص

- الشيفرة المصدرية: [ترخيص MIT](LICENSE).
- رسوم Foxmosa (الصور في `wear/src/main/res/drawable-nodpi/` و`screenshot/`): © ECBp وTatit وIndigo وIrvin، مرخّصة بموجب CC BY-NC-SA، ولا يشملها ترخيص MIT.
- `tools/wff-validator/`: © Google، مرخّصة بموجب [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## مشاريع ذات صلة

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — هذا المشروع
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)

</div>
