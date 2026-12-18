<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Foxmosa 錶面圖示" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>把 MozTW 吉祥物狐耳摩莎戴在手腕上。</strong><br />
  以 Watch Face Format 打造的 Wear OS 錶面，支援圓形與方形手錶。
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
  <strong>繁體中文</strong> ·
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
  <img src="screenshot/banner.jpg" alt="狐耳摩莎橫幅" width="720" />
</p>

> 狐耳摩莎（Foxmosa）是 MozTW 台灣 Mozilla 社群的吉祥物。Mozilla 推出了 Firefox 瀏覽器、Thunderbird 郵件軟體等產品。插畫作者：ECBp、Tatit、Indigo、Irvin（CC BY-NC-SA）。

---

## 截圖

於 Wear OS 4 模擬器上擷取。

| | 一般模式 | 微亮模式 |
| --- | :---: | :---: |
| 圓形 | <img src="screenshot/wff_round.png" alt="圓形 · 一般模式" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="圓形 · 微亮模式" width="220" /> |
| 方形 | <img src="screenshot/wff_square.png" alt="方形 · 一般模式" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="方形 · 微亮模式" width="220" /> |

## 特色

- **24 小時制時間**，附柔和陰影。
- 右下角顯示**電量**。
- **圓形與方形版面**：手錶會自動選用符合螢幕的版面。
- **微亮模式**：使用黑白網點插畫，讓螢幕大部分保持暗色。
- **手錶上不執行程式碼**：以 Watch Face Format 撰寫、由系統繪製，更省電。

## 下載

可於 Google Play 下載，適用 Wear OS 4 以上的手錶。

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="前往 Google Play 下載" /></a>

## 系統需求

- 搭載 **Wear OS 4**（API 33）以上版本的手錶。
- 建置環境：**Android Studio**，搭配 Android SDK 36 與 JDK 17 以上（可使用 Android Studio 內建的 JDK）。

## 建置與安裝

1. 複製（clone）程式碼庫。

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. 用 Android Studio 開啟專案。
3. 用以下任一方式連接手錶：
   - USB
   - Wi-Fi 偵錯（手錶上的**設定 → 開發人員選項**）
   - 藍牙，搭配 [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) 腳本
4. 安裝 `wear` 模組。

   ```sh
   ./gradlew :wear:installDebug
   ```

   若要從 Android Studio 執行，請開啟 `wear` 的執行設定，將 **Launch Options → Launch** 設為 **Nothing**，因為錶面沒有 Activity。
5. 在手錶上長按目前的錶面，然後選擇 **Foxmosa MozTW**。

## 驗證錶面

建置時會使用 Google 的 [Watch Face Format 驗證工具](https://github.com/google/watchface)檢查錶面 XML，檔案無效時建置會失敗。

```sh
./gradlew test                    # 也會執行驗證
./gradlew :wear:validateWatchFace # 只執行驗證
```

驗證報告會儲存在 `wear/build/reports/wff-validation/report.txt`。

## 專案結構

| 路徑 | 說明 |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | 圓形錶面版面 |
| `wear/src/main/res/raw/watchface_rect.xml` | 方形錶面版面 |
| `wear/src/main/res/xml/watch_face_shapes.xml` | 依螢幕形狀選擇版面 |
| `wear/src/main/res/drawable-nodpi/` | 背景與預覽圖 |
| `app/` | 手機端配套 App（預留） |
| `tools/wff-validator/` | Google 的 Watch Face Format 驗證工具，供建置使用 |

## 授權

- 原始碼：[MIT 授權](LICENSE)。
- 狐耳摩莎插畫（`wear/src/main/res/drawable-nodpi/` 與 `screenshot/` 中的圖片）：© ECBp、Tatit、Indigo、Irvin，採用 CC BY-NC-SA 授權，不適用 MIT 授權。
- `tools/wff-validator/`：© Google，採用 [Apache License 2.0](tools/wff-validator/LICENSE.txt) 授權。

Copyright (c) 2015-2026 JohnnyWorks-TW

## 相關專案

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — 本專案
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
