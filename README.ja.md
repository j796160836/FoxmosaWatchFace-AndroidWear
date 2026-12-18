<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Foxmosa ウォッチフェイスのアイコン" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>MozTW のマスコット、Foxmosa を手首に。</strong><br />
  Watch Face Format で作られた Wear OS 用ウォッチフェイス。丸型と角型のウォッチに対応。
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
  <strong>日本語</strong> ·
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
  <img src="screenshot/banner.jpg" alt="Foxmosa のバナー" width="720" />
</p>

> Foxmosa（狐耳摩莎）は、Mozilla 台湾コミュニティ MozTW のマスコットです。Mozilla は Firefox ブラウザや Thunderbird メールクライアントなどの製品を開発しています。イラスト：ECBp、Tatit、Indigo、Irvin（CC BY-NC-SA）。

---

## スクリーンショット

Wear OS 4 エミュレータで撮影。

| | 通常モード | アンビエントモード |
| --- | :---: | :---: |
| 丸型 | <img src="screenshot/wff_round.png" alt="丸型 · 通常モード" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="丸型 · アンビエントモード" width="220" /> |
| 角型 | <img src="screenshot/wff_square.png" alt="角型 · 通常モード" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="角型 · アンビエントモード" width="220" /> |

## 特長

- やわらかな影付きの **24 時間表示**。
- 右下に**バッテリー残量**を表示。
- **丸型と角型のレイアウト**：画面に合ったレイアウトをウォッチが自動で選びます。
- **アンビエントモード**：白黒のディザ処理イラストで、画面の大部分を暗く保ちます。
- **ウォッチ上でコードを実行しない**：Watch Face Format で記述し、システムが描画するため省電力です。

## ダウンロード

Google Play で配信中。Wear OS 4 以降のウォッチに対応しています。

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Google Play で手に入れよう" /></a>

## 動作環境

- **Wear OS 4**（API 33）以降を搭載したウォッチ。
- ビルドには **Android Studio**、Android SDK 36、JDK 17 以降が必要です（Android Studio 同梱の JDK を使用できます）。

## ビルドとインストール

1. リポジトリをクローンします。

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Android Studio でプロジェクトを開きます。
3. 次のいずれかの方法でウォッチを接続します。
   - USB
   - Wi-Fi デバッグ（ウォッチの**設定 → 開発者向けオプション**）
   - Bluetooth（[ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) スクリプトを使用）
4. `wear` モジュールをインストールします。

   ```sh
   ./gradlew :wear:installDebug
   ```

   Android Studio から実行する場合は、`wear` の実行構成を開き、**Launch Options → Launch** を **Nothing** に設定してください。ウォッチフェイスには Activity がないためです。
5. ウォッチで現在のウォッチフェイスを長押しし、**Foxmosa MozTW** を選びます。

## ウォッチフェイスの検証

ビルド時に Google の [Watch Face Format バリデータ](https://github.com/google/watchface)でウォッチフェイスの XML をチェックします。無効なファイルがあるとビルドは失敗します。

```sh
./gradlew test                    # 検証も実行
./gradlew :wear:validateWatchFace # 検証のみ
```

レポートは `wear/build/reports/wff-validation/report.txt` に保存されます。

## プロジェクト構成

| パス | 説明 |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | 丸型ウォッチフェイスのレイアウト |
| `wear/src/main/res/raw/watchface_rect.xml` | 角型ウォッチフェイスのレイアウト |
| `wear/src/main/res/xml/watch_face_shapes.xml` | 画面の形に応じてレイアウトを選択 |
| `wear/src/main/res/drawable-nodpi/` | 背景とプレビュー画像 |
| `app/` | スマートフォン用コンパニオンアプリ（プレースホルダー） |
| `tools/wff-validator/` | ビルドで使う Google の Watch Face Format バリデータ |

## ライセンス

- ソースコード：[MIT ライセンス](LICENSE)。
- Foxmosa のイラスト（`wear/src/main/res/drawable-nodpi/` と `screenshot/` 内の画像）：© ECBp、Tatit、Indigo、Irvin。CC BY-NC-SA でライセンスされており、MIT ライセンスの対象外です。
- `tools/wff-validator/`：© Google。[Apache License 2.0](tools/wff-validator/LICENSE.txt) でライセンスされています。

Copyright (c) 2015-2026 JohnnyWorks-TW

## 関連プロジェクト

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — このプロジェクト
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
