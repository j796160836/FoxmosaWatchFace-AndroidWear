<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Foxmosa 워치 페이스 아이콘" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>MozTW 마스코트 Foxmosa를 손목 위에.</strong><br />
  Watch Face Format으로 만든 Wear OS 워치 페이스로, 원형과 사각형 워치를 지원합니다.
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
  <strong>한국어</strong> ·
  <a href="README.es.md">Español</a> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Foxmosa 배너" width="720" />
</p>

> Foxmosa(狐耳摩莎)는 대만 Mozilla 커뮤니티 MozTW의 마스코트입니다. Mozilla는 Firefox 브라우저, Thunderbird 이메일 클라이언트 등의 제품을 만듭니다. 일러스트: ECBp, Tatit, Indigo, Irvin(CC BY-NC-SA).

---

## 스크린샷

Wear OS 4 에뮬레이터에서 캡처했습니다.

| | 일반 모드 | 주변광 모드 |
| --- | :---: | :---: |
| 원형 | <img src="screenshot/wff_round.png" alt="원형 · 일반 모드" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="원형 · 주변광 모드" width="220" /> |
| 사각형 | <img src="screenshot/wff_square.png" alt="사각형 · 일반 모드" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="사각형 · 주변광 모드" width="220" /> |

## 특징

- 부드러운 그림자가 있는 **24시간제 시계**.
- 오른쪽 아래에 **배터리 잔량** 표시.
- **원형 및 사각형 레이아웃**: 워치가 화면에 맞는 레이아웃을 자동으로 선택합니다.
- **주변광 모드**: 흑백 디더링 일러스트로 화면 대부분을 어둡게 유지합니다.
- **워치에서 코드를 실행하지 않음**: Watch Face Format으로 작성되어 시스템이 그리므로 배터리를 절약합니다.

## 다운로드

Google Play에서 받을 수 있으며, Wear OS 4 이상을 실행하는 워치를 지원합니다.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Google Play에서 다운로드" /></a>

## 요구 사항

- **Wear OS 4**(API 33) 이상을 실행하는 워치.
- 빌드하려면 Android SDK 36과 JDK 17 이상이 설치된 **Android Studio**가 필요합니다(Android Studio에 포함된 JDK 사용 가능).

## 빌드 및 설치

1. 저장소를 클론합니다.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Android Studio에서 프로젝트를 엽니다.
3. 다음 중 한 가지 방법으로 워치를 연결합니다.
   - USB
   - Wi-Fi 디버깅(워치의 **설정 → 개발자 옵션**)
   - 블루투스([ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82) 스크립트 사용)
4. `wear` 모듈을 설치합니다.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Android Studio에서 실행하려면 `wear` 실행 구성을 열고 **Launch Options → Launch**를 **Nothing**으로 설정하세요. 워치 페이스에는 Activity가 없기 때문입니다.
5. 워치에서 현재 워치 페이스를 길게 누른 다음 **Foxmosa MozTW**를 선택합니다.

## 워치 페이스 검증

빌드할 때 Google의 [Watch Face Format 검증 도구](https://github.com/google/watchface)로 워치 페이스 XML을 검사합니다. 파일이 유효하지 않으면 빌드가 실패합니다.

```sh
./gradlew test                    # 검증도 함께 실행
./gradlew :wear:validateWatchFace # 검증만 실행
```

보고서는 `wear/build/reports/wff-validation/report.txt`에 저장됩니다.

## 프로젝트 구조

| 경로 | 설명 |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | 원형 워치 페이스 레이아웃 |
| `wear/src/main/res/raw/watchface_rect.xml` | 사각형 워치 페이스 레이아웃 |
| `wear/src/main/res/xml/watch_face_shapes.xml` | 화면 모양에 따라 레이아웃 선택 |
| `wear/src/main/res/drawable-nodpi/` | 배경 및 미리보기 이미지 |
| `app/` | 휴대전화용 컴패니언 앱(자리 표시자) |
| `tools/wff-validator/` | 빌드에서 사용하는 Google의 Watch Face Format 검증 도구 |

## 라이선스

- 소스 코드: [MIT 라이선스](LICENSE).
- Foxmosa 일러스트(`wear/src/main/res/drawable-nodpi/` 및 `screenshot/`의 이미지): © ECBp, Tatit, Indigo, Irvin. CC BY-NC-SA 라이선스이며 MIT 라이선스가 적용되지 않습니다.
- `tools/wff-validator/`: © Google. [Apache License 2.0](tools/wff-validator/LICENSE.txt) 라이선스.

Copyright (c) 2015-2026 JohnnyWorks-TW

## 관련 프로젝트

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — 이 프로젝트
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
