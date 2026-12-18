<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Foxmosa 表盘图标" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>把 MozTW 吉祥物狐耳摩莎戴在手腕上。</strong><br />
  使用 Watch Face Format 打造的 Wear OS 表盘，支持圆形和方形手表。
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
  <strong>简体中文</strong> ·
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
  <img src="screenshot/banner.jpg" alt="狐耳摩莎横幅" width="720" />
</p>

> 狐耳摩莎（Foxmosa）是 MozTW 台湾 Mozilla 社区的吉祥物。Mozilla 推出了 Firefox 浏览器、Thunderbird 邮件客户端等产品。插画作者：ECBp、Tatit、Indigo、Irvin（CC BY-NC-SA）。

---

## 截图

在 Wear OS 4 模拟器上截取。

| | 常规模式 | 微光模式 |
| --- | :---: | :---: |
| 圆形 | <img src="screenshot/wff_round.png" alt="圆形 · 常规模式" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="圆形 · 微光模式" width="220" /> |
| 方形 | <img src="screenshot/wff_square.png" alt="方形 · 常规模式" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="方形 · 微光模式" width="220" /> |

## 特性

- **24 小时制时间**，带柔和阴影。
- 右下角显示**电量**。
- **圆形和方形布局**：手表会自动选用与屏幕匹配的布局。
- **微光模式**：使用黑白网点插画，让屏幕大部分保持暗色。
- **手表上不运行代码**：使用 Watch Face Format 编写、由系统绘制，更省电。

## 下载

可在 Google Play 下载，适用于 Wear OS 4 及以上版本的手表。

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="前往 Google Play 下载" /></a>

## 系统要求

- 运行 **Wear OS 4**（API 33）及以上版本的手表。
- 构建环境：**Android Studio**，搭配 Android SDK 36 和 JDK 17 及以上（可使用 Android Studio 自带的 JDK）。

## 构建与安装

1. 克隆代码仓库。

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. 用 Android Studio 打开项目。
3. 通过以下任一方式连接手表：
   - USB
   - Wi-Fi 调试（手表上的**设置 → 开发者选项**）
   - 蓝牙，配合 [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) 脚本
4. 安装 `wear` 模块。

   ```sh
   ./gradlew :wear:installDebug
   ```

   如果要从 Android Studio 运行，请打开 `wear` 的运行配置，把 **Launch Options → Launch** 设为 **Nothing**，因为表盘没有 Activity。
5. 在手表上长按当前表盘，然后选择 **Foxmosa MozTW**。

## 校验表盘

构建时会使用 Google 的 [Watch Face Format 校验工具](https://github.com/google/watchface)检查表盘 XML，文件无效时构建会失败。

```sh
./gradlew test                    # 同时运行校验
./gradlew :wear:validateWatchFace # 仅运行校验
```

校验报告保存在 `wear/build/reports/wff-validation/report.txt`。

## 项目结构

| 路径 | 说明 |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | 圆形表盘布局 |
| `wear/src/main/res/raw/watchface_rect.xml` | 方形表盘布局 |
| `wear/src/main/res/xml/watch_face_shapes.xml` | 按屏幕形状选择布局 |
| `wear/src/main/res/drawable-nodpi/` | 背景和预览图 |
| `app/` | 手机端配套应用（预留） |
| `tools/wff-validator/` | Google 的 Watch Face Format 校验工具，供构建使用 |

## 许可证

- 源代码：[MIT 许可证](LICENSE)。
- 狐耳摩莎插画（`wear/src/main/res/drawable-nodpi/` 和 `screenshot/` 中的图片）：© ECBp、Tatit、Indigo、Irvin，采用 CC BY-NC-SA 许可，不适用 MIT 许可证。
- `tools/wff-validator/`：© Google，采用 [Apache License 2.0](tools/wff-validator/LICENSE.txt) 许可。

Copyright (c) 2015-2026 JohnnyWorks-TW

## 相关项目

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — 本项目
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
