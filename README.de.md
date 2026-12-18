<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Symbol des Foxmosa-Zifferblatts" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, das Maskottchen von MozTW, an deinem Handgelenk.</strong><br />
  Ein Wear OS-Zifferblatt, erstellt mit Watch Face Format, für runde und eckige Uhren.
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
  <strong>Deutsch</strong> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Foxmosa-Banner" width="720" />
</p>

> Foxmosa (狐耳摩莎) ist das Maskottchen von MozTW, der Mozilla-Community in Taiwan. Mozilla entwickelt Produkte wie den Browser Firefox und den E-Mail-Client Thunderbird. Illustrationen von ECBp, Tatit, Indigo und Irvin (CC BY-NC-SA).

---

## Screenshots

Aufgenommen im Wear OS 4-Emulator.

| | Interaktiv | Inaktiv (Ambient) |
| --- | :---: | :---: |
| Rund | <img src="screenshot/wff_round.png" alt="Rund · Interaktiv" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Rund · Inaktiv (Ambient)" width="220" /> |
| Eckig | <img src="screenshot/wff_square.png" alt="Eckig · Interaktiv" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Eckig · Inaktiv (Ambient)" width="220" /> |

## Funktionen

- **24-Stunden-Uhrzeit** mit weichem Schlagschatten.
- **Akkustand** unten rechts.
- **Runde und eckige Layouts**: Die Uhr wählt das Layout, das zu ihrem Display passt.
- **Ambient-Modus**: gerasterte Schwarz-Weiß-Illustration, die das Display größtenteils dunkel hält.
- **Kein Code auf der Uhr**: in Watch Face Format geschrieben und vom System gezeichnet, das spart Akku.

## Download

Bei Google Play erhältlich für Uhren mit Wear OS 4 oder höher.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Jetzt bei Google Play" /></a>

## Voraussetzungen

- Eine Uhr mit **Wear OS 4** (API 33) oder höher.
- Zum Bauen: **Android Studio** mit Android SDK 36 und JDK 17 oder höher (das mit Android Studio gelieferte JDK funktioniert).

## Bauen und installieren

1. Klone das Repository.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Öffne das Projekt in Android Studio.
3. Verbinde deine Uhr auf eine dieser Arten:
   - USB
   - WLAN-Debugging (**Einstellungen → Entwickleroptionen** auf der Uhr)
   - Bluetooth, mit dem Skript [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Installiere das Modul `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Um es aus Android Studio zu starten, öffne die Ausführungskonfiguration von `wear` und setze **Launch Options → Launch** auf **Nothing**, da das Zifferblatt keine Activity hat.
5. Halte auf der Uhr das aktuelle Zifferblatt gedrückt und wähle **Foxmosa MozTW**.

## Zifferblatt validieren

Der Build prüft das Zifferblatt-XML mit dem [Watch Face Format-Validator](https://github.com/google/watchface) von Google. Eine ungültige Datei lässt den Build fehlschlagen.

```sh
./gradlew test                    # führt auch die Validierung aus
./gradlew :wear:validateWatchFace # nur Validierung
```

Der Bericht wird unter `wear/build/reports/wff-validation/report.txt` gespeichert.

## Projektstruktur

| Pfad | Beschreibung |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Layout des runden Zifferblatts |
| `wear/src/main/res/raw/watchface_rect.xml` | Layout des eckigen Zifferblatts |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Wählt das Layout je nach Displayform |
| `wear/src/main/res/drawable-nodpi/` | Hintergründe und Vorschaubild |
| `app/` | Begleit-App für das Smartphone (Platzhalter) |
| `tools/wff-validator/` | Watch Face Format-Validator von Google, vom Build verwendet |

## Lizenz

- Quellcode: [MIT-Lizenz](LICENSE).
- Foxmosa-Illustrationen (Bilder in `wear/src/main/res/drawable-nodpi/` und `screenshot/`): © ECBp, Tatit, Indigo und Irvin, lizenziert unter CC BY-NC-SA. Sie fallen nicht unter die MIT-Lizenz.
- `tools/wff-validator/`: © Google, lizenziert unter der [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Verwandte Projekte

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — dieses Projekt
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
