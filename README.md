<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Foxmosa watch face icon" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, the MozTW mascot, on your wrist.</strong><br />
  A Wear OS watch face built with Watch Face Format, for round and square watches.
</p>

<p align="center">
  <a href="LICENSE"><img alt="License: MIT" src="https://img.shields.io/badge/license-MIT-blue" /></a>
  <img alt="Wear OS 4+" src="https://img.shields.io/badge/Wear%20OS-4%2B-4285f4" />
  <img alt="Watch Face Format v1" src="https://img.shields.io/badge/Watch%20Face%20Format-v1-34a853" />
  <img alt="Round and square" src="https://img.shields.io/badge/shapes-round%20%7C%20square-e66000" />
  <a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img alt="Google Play" src="https://img.shields.io/badge/Google%20Play-download-01875f" /></a>
</p>

<p align="center">
  <strong>English</strong> ·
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
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Foxmosa banner" width="720" />
</p>

> Foxmosa (狐耳摩莎) is the mascot of MozTW, the Mozilla Taiwan Community. Mozilla makes products such as the Firefox browser and the Thunderbird email client. Artwork by ECBp, Tatit, Indigo, and Irvin (CC BY-NC-SA).

---

## Screenshots

Captured on the Wear OS 4 emulator.

| | Interactive | Ambient |
| --- | :---: | :---: |
| Round | <img src="screenshot/wff_round.png" alt="Round · Interactive" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Round · Ambient" width="220" /> |
| Square | <img src="screenshot/wff_square.png" alt="Square · Interactive" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Square · Ambient" width="220" /> |

## Features

- **24-hour time** with a soft drop shadow.
- **Battery level** in the lower right.
- **Round and square layouts**: the watch picks the one that matches its screen.
- **Ambient mode**: dithered black-and-white artwork that keeps the screen mostly dark.
- **No code on the watch**: written in Watch Face Format and drawn by the system, which saves battery.

## Download

Available on Google Play for watches running Wear OS 4 or later.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Get it on Google Play" /></a>

## Requirements

- A watch running **Wear OS 4** (API 33) or later.
- To build: **Android Studio** with Android SDK 36 and JDK 17 or later (the JDK bundled with Android Studio works).

## Build and install

1. Clone the repository.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Open the project in Android Studio.
3. Connect your watch in one of these ways:
   - USB
   - Wi-Fi debugging (**Settings → Developer options** on the watch)
   - Bluetooth, with the [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) script
4. Install the `wear` module.

   ```sh
   ./gradlew :wear:installDebug
   ```

   To run it from Android Studio instead, open the `wear` run configuration and set **Launch Options → Launch** to **Nothing**, because the watch face has no activity.
5. On the watch, touch and hold the current watch face, then choose **Foxmosa MozTW**.

## Validate the watch face

The build checks the watch face XML with Google's [Watch Face Format validator](https://github.com/google/watchface). An invalid file fails the build.

```sh
./gradlew test                    # also runs the validation
./gradlew :wear:validateWatchFace # validation only
```

The report is saved to `wear/build/reports/wff-validation/report.txt`.

## Project structure

| Path | Description |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Round watch face layout |
| `wear/src/main/res/raw/watchface_rect.xml` | Square watch face layout |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Picks the layout for each screen shape |
| `wear/src/main/res/drawable-nodpi/` | Backgrounds and preview image |
| `app/` | Phone companion app (placeholder) |
| `tools/wff-validator/` | Google's Watch Face Format validator, used by the build |

## License

- Source code: [MIT License](LICENSE).
- Foxmosa artwork (images in `wear/src/main/res/drawable-nodpi/` and `screenshot/`): © ECBp, Tatit, Indigo, and Irvin, licensed under CC BY-NC-SA. It is not covered by the MIT License.
- `tools/wff-validator/`: © Google, licensed under the [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Related projects

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — this project
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
