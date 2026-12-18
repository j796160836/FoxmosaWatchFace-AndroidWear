<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Значок циферблата Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, талисман MozTW, на вашем запястье.</strong><br />
  Циферблат для Wear OS, созданный на Watch Face Format, для круглых и квадратных часов.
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
  <strong>Русский</strong> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Баннер Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) — талисман MozTW, тайваньского сообщества Mozilla. Mozilla создаёт такие продукты, как браузер Firefox и почтовый клиент Thunderbird. Иллюстрации: ECBp, Tatit, Indigo и Irvin (CC BY-NC-SA).

---

## Скриншоты

Сделаны в эмуляторе Wear OS 4.

| | Обычный режим | Режим ожидания |
| --- | :---: | :---: |
| Круглый | <img src="screenshot/wff_round.png" alt="Круглый · Обычный режим" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Круглый · Режим ожидания" width="220" /> |
| Квадратный | <img src="screenshot/wff_square.png" alt="Квадратный · Обычный режим" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Квадратный · Режим ожидания" width="220" /> |

## Возможности

- **Время в 24-часовом формате** с мягкой тенью.
- **Уровень заряда** в правом нижнем углу.
- **Круглый и квадратный макеты**: часы сами выбирают тот, что подходит к их экрану.
- **Режим ожидания**: чёрно-белая иллюстрация с растрированием, экран остаётся в основном тёмным.
- **Никакого кода на часах**: циферблат описан на Watch Face Format и отрисовывается системой, что экономит заряд.

## Скачать

Доступно в Google Play для часов с Wear OS 4 и новее.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Доступно в Google Play" /></a>

## Требования

- Часы с **Wear OS 4** (API 33) или новее.
- Для сборки: **Android Studio** с Android SDK 36 и JDK 17 или новее (подойдёт JDK, встроенный в Android Studio).

## Сборка и установка

1. Клонируйте репозиторий.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Откройте проект в Android Studio.
3. Подключите часы одним из способов:
   - USB
   - Отладка по Wi-Fi (**Настройки → Для разработчиков** на часах)
   - Bluetooth, с помощью скрипта [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Установите модуль `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Чтобы запускать его из Android Studio, откройте конфигурацию запуска `wear` и установите **Launch Options → Launch** в значение **Nothing**: у циферблата нет Activity.
5. На часах нажмите и удерживайте текущий циферблат, затем выберите **Foxmosa MozTW**.

## Проверка циферблата

При сборке XML циферблата проверяется [валидатором Watch Face Format](https://github.com/google/watchface) от Google. Если файл некорректен, сборка завершается с ошибкой.

```sh
./gradlew test                    # также запускает проверку
./gradlew :wear:validateWatchFace # только проверка
```

Отчёт сохраняется в `wear/build/reports/wff-validation/report.txt`.

## Структура проекта

| Путь | Описание |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Макет круглого циферблата |
| `wear/src/main/res/raw/watchface_rect.xml` | Макет квадратного циферблата |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Выбирает макет по форме экрана |
| `wear/src/main/res/drawable-nodpi/` | Фоны и изображение для предпросмотра |
| `app/` | Приложение-компаньон для телефона (заготовка) |
| `tools/wff-validator/` | Валидатор Watch Face Format от Google, используется при сборке |

## Лицензия

- Исходный код: [лицензия MIT](LICENSE).
- Иллюстрации Foxmosa (изображения в `wear/src/main/res/drawable-nodpi/` и `screenshot/`): © ECBp, Tatit, Indigo и Irvin, лицензия CC BY-NC-SA. На них лицензия MIT не распространяется.
- `tools/wff-validator/`: © Google, лицензия [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Связанные проекты

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — этот проект
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
