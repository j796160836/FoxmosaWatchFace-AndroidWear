<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Icona del quadrante Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, la mascotte di MozTW, al tuo polso.</strong><br />
  Un quadrante per Wear OS realizzato con Watch Face Format, per orologi rotondi e quadrati.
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
  <strong>Italiano</strong> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Banner di Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) è la mascotte di MozTW, la comunità Mozilla di Taiwan. Mozilla realizza prodotti come il browser Firefox e il client di posta Thunderbird. Illustrazioni di ECBp, Tatit, Indigo e Irvin (CC BY-NC-SA).

---

## Screenshot

Acquisiti sull'emulatore Wear OS 4.

| | Interattivo | Ambient |
| --- | :---: | :---: |
| Rotondo | <img src="screenshot/wff_round.png" alt="Rotondo · Interattivo" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Rotondo · Ambient" width="220" /> |
| Quadrato | <img src="screenshot/wff_square.png" alt="Quadrato · Interattivo" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Quadrato · Ambient" width="220" /> |

## Funzionalità

- **Ora nel formato 24 ore** con un'ombra morbida.
- **Livello della batteria** in basso a destra.
- **Layout rotondo e quadrato**: l'orologio sceglie quello adatto al suo schermo.
- **Modalità ambient**: illustrazione in bianco e nero con retinatura, che mantiene lo schermo in gran parte scuro.
- **Nessun codice sull'orologio**: scritto in Watch Face Format e disegnato dal sistema, per risparmiare batteria.

## Download

Disponibile su Google Play per orologi con Wear OS 4 o versioni successive.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Disponibile su Google Play" /></a>

## Requisiti

- Un orologio con **Wear OS 4** (API 33) o versioni successive.
- Per compilare: **Android Studio** con Android SDK 36 e JDK 17 o versioni successive (va bene il JDK incluso in Android Studio).

## Compilazione e installazione

1. Clona il repository.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Apri il progetto in Android Studio.
3. Collega l'orologio in uno di questi modi:
   - USB
   - Debug Wi-Fi (**Impostazioni → Opzioni sviluppatore** sull'orologio)
   - Bluetooth, con lo script [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Installa il modulo `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Per avviarlo da Android Studio, apri la configurazione di esecuzione di `wear` e imposta **Launch Options → Launch** su **Nothing**, perché il quadrante non ha alcuna activity.
5. Sull'orologio, tieni premuto il quadrante attuale e scegli **Foxmosa MozTW**.

## Convalidare il quadrante

La compilazione controlla l'XML del quadrante con il [validatore Watch Face Format](https://github.com/google/watchface) di Google. Un file non valido fa fallire la compilazione.

```sh
./gradlew test                    # esegue anche la convalida
./gradlew :wear:validateWatchFace # solo convalida
```

Il report viene salvato in `wear/build/reports/wff-validation/report.txt`.

## Struttura del progetto

| Percorso | Descrizione |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Layout del quadrante rotondo |
| `wear/src/main/res/raw/watchface_rect.xml` | Layout del quadrante quadrato |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Sceglie il layout in base alla forma dello schermo |
| `wear/src/main/res/drawable-nodpi/` | Sfondi e immagine di anteprima |
| `app/` | App companion per lo smartphone (segnaposto) |
| `tools/wff-validator/` | Validatore Watch Face Format di Google, usato dalla compilazione |

## Licenza

- Codice sorgente: [licenza MIT](LICENSE).
- Illustrazioni di Foxmosa (immagini in `wear/src/main/res/drawable-nodpi/` e `screenshot/`): © ECBp, Tatit, Indigo e Irvin, con licenza CC BY-NC-SA. Non sono coperte dalla licenza MIT.
- `tools/wff-validator/`: © Google, con [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Progetti correlati

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — questo progetto
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
