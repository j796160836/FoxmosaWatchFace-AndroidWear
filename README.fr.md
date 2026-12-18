<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Icône du cadran Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, la mascotte de MozTW, à votre poignet.</strong><br />
  Un cadran Wear OS conçu avec Watch Face Format, pour montres rondes et carrées.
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
  <strong>Français</strong> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Bannière Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) est la mascotte de MozTW, la communauté Mozilla de Taïwan. Mozilla développe des produits comme le navigateur Firefox et le client de messagerie Thunderbird. Illustrations d'ECBp, Tatit, Indigo et Irvin (CC BY-NC-SA).

---

## Captures d'écran

Réalisées sur l'émulateur Wear OS 4.

| | Interactif | Ambiant |
| --- | :---: | :---: |
| Rond | <img src="screenshot/wff_round.png" alt="Rond · Interactif" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Rond · Ambiant" width="220" /> |
| Carré | <img src="screenshot/wff_square.png" alt="Carré · Interactif" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Carré · Ambiant" width="220" /> |

## Fonctionnalités

- **Heure au format 24 heures** avec une ombre portée douce.
- **Niveau de batterie** en bas à droite.
- **Mises en page ronde et carrée** : la montre choisit celle qui correspond à son écran.
- **Mode ambiant** : illustration en noir et blanc tramée, qui garde l'écran majoritairement sombre.
- **Aucun code sur la montre** : écrit en Watch Face Format et dessiné par le système, ce qui économise la batterie.

## Téléchargement

Disponible sur Google Play pour les montres sous Wear OS 4 ou version ultérieure.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Disponible sur Google Play" /></a>

## Configuration requise

- Une montre sous **Wear OS 4** (API 33) ou version ultérieure.
- Pour compiler : **Android Studio** avec Android SDK 36 et JDK 17 ou version ultérieure (le JDK fourni avec Android Studio convient).

## Compiler et installer

1. Clonez le dépôt.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Ouvrez le projet dans Android Studio.
3. Connectez votre montre de l'une des façons suivantes :
   - USB
   - Débogage Wi-Fi (**Paramètres → Options pour les développeurs** sur la montre)
   - Bluetooth, avec le script [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Installez le module `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Pour l'exécuter depuis Android Studio, ouvrez la configuration d'exécution de `wear` et réglez **Launch Options → Launch** sur **Nothing**, car le cadran n'a pas d'activité.
5. Sur la montre, appuyez de manière prolongée sur le cadran actuel, puis choisissez **Foxmosa MozTW**.

## Valider le cadran

La compilation vérifie le XML du cadran avec le [validateur Watch Face Format](https://github.com/google/watchface) de Google. Un fichier non valide fait échouer la compilation.

```sh
./gradlew test                    # lance aussi la validation
./gradlew :wear:validateWatchFace # validation seule
```

Le rapport est enregistré dans `wear/build/reports/wff-validation/report.txt`.

## Structure du projet

| Chemin | Description |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Mise en page du cadran rond |
| `wear/src/main/res/raw/watchface_rect.xml` | Mise en page du cadran carré |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Choisit la mise en page selon la forme de l'écran |
| `wear/src/main/res/drawable-nodpi/` | Arrière-plans et image d'aperçu |
| `app/` | Application compagnon pour téléphone (provisoire) |
| `tools/wff-validator/` | Validateur Watch Face Format de Google, utilisé par la compilation |

## Licence

- Code source : [licence MIT](LICENSE).
- Illustrations de Foxmosa (images dans `wear/src/main/res/drawable-nodpi/` et `screenshot/`) : © ECBp, Tatit, Indigo et Irvin, sous licence CC BY-NC-SA. Elles ne sont pas couvertes par la licence MIT.
- `tools/wff-validator/` : © Google, sous [licence Apache 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Projets associés

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — ce projet
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
