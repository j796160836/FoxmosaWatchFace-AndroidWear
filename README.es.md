<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Icono de la esfera Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, la mascota de MozTW, en tu muñeca.</strong><br />
  Una esfera para Wear OS creada con Watch Face Format, para relojes redondos y cuadrados.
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
  <strong>Español</strong> ·
  <a href="README.fr.md">Français</a> ·
  <a href="README.de.md">Deutsch</a> ·
  <a href="README.it.md">Italiano</a> ·
  <a href="README.pt-BR.md">Português (Brasil)</a> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Banner de Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) es la mascota de MozTW, la comunidad de Mozilla en Taiwán. Mozilla crea productos como el navegador Firefox y el cliente de correo Thunderbird. Ilustraciones de ECBp, Tatit, Indigo e Irvin (CC BY-NC-SA).

---

## Capturas de pantalla

Capturadas en el emulador de Wear OS 4.

| | Interactivo | Ambiente |
| --- | :---: | :---: |
| Redondo | <img src="screenshot/wff_round.png" alt="Redondo · Interactivo" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Redondo · Ambiente" width="220" /> |
| Cuadrado | <img src="screenshot/wff_square.png" alt="Cuadrado · Interactivo" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Cuadrado · Ambiente" width="220" /> |

## Características

- **Hora en formato de 24 horas** con una sombra suave.
- **Nivel de batería** en la esquina inferior derecha.
- **Diseños redondo y cuadrado**: el reloj elige el que corresponde a su pantalla.
- **Modo ambiente**: ilustración en blanco y negro con tramado que mantiene la pantalla mayormente oscura.
- **Sin código en el reloj**: escrita en Watch Face Format y dibujada por el sistema, lo que ahorra batería.

## Descarga

Disponible en Google Play para relojes con Wear OS 4 o posterior.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Disponible en Google Play" /></a>

## Requisitos

- Un reloj con **Wear OS 4** (API 33) o posterior.
- Para compilar: **Android Studio** con Android SDK 36 y JDK 17 o posterior (sirve el JDK incluido en Android Studio).

## Compilar e instalar

1. Clona el repositorio.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Abre el proyecto en Android Studio.
3. Conecta el reloj de una de estas formas:
   - USB
   - Depuración por Wi-Fi (**Ajustes → Opciones para desarrolladores** en el reloj)
   - Bluetooth, con el script [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Instala el módulo `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Para ejecutarlo desde Android Studio, abre la configuración de ejecución de `wear` y establece **Launch Options → Launch** en **Nothing**, ya que la esfera no tiene ninguna actividad.
5. En el reloj, mantén pulsada la esfera actual y elige **Foxmosa MozTW**.

## Validar la esfera

La compilación revisa el XML de la esfera con el [validador de Watch Face Format](https://github.com/google/watchface) de Google. Si un archivo no es válido, la compilación falla.

```sh
./gradlew test                    # también ejecuta la validación
./gradlew :wear:validateWatchFace # solo la validación
```

El informe se guarda en `wear/build/reports/wff-validation/report.txt`.

## Estructura del proyecto

| Ruta | Descripción |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Diseño de la esfera redonda |
| `wear/src/main/res/raw/watchface_rect.xml` | Diseño de la esfera cuadrada |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Elige el diseño según la forma de la pantalla |
| `wear/src/main/res/drawable-nodpi/` | Fondos e imagen de vista previa |
| `app/` | App complementaria para el teléfono (provisional) |
| `tools/wff-validator/` | Validador de Watch Face Format de Google, usado en la compilación |

## Licencia

- Código fuente: [Licencia MIT](LICENSE).
- Ilustraciones de Foxmosa (imágenes en `wear/src/main/res/drawable-nodpi/` y `screenshot/`): © ECBp, Tatit, Indigo e Irvin, con licencia CC BY-NC-SA. No están cubiertas por la Licencia MIT.
- `tools/wff-validator/`: © Google, con [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Proyectos relacionados

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — este proyecto
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
