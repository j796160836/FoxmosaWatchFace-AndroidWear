<p align="center">
  <img src="screenshot/foxmosa_icon.png" alt="Ícone do mostrador Foxmosa" width="112" height="112" />
</p>

<h1 align="center">Foxmosa Watch Face 狐耳摩莎</h1>

<p align="center">
  <strong>Foxmosa, o mascote da MozTW, no seu pulso.</strong><br />
  Um mostrador para Wear OS feito com Watch Face Format, para relógios redondos e quadrados.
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
  <strong>Português (Brasil)</strong> ·
  <a href="README.ru.md">Русский</a> ·
  <a href="README.ar.md">العربية</a>
</p>

<p align="center">
  <img src="screenshot/banner.jpg" alt="Banner do Foxmosa" width="720" />
</p>

> Foxmosa (狐耳摩莎) é o mascote da MozTW, a comunidade Mozilla de Taiwan. A Mozilla cria produtos como o navegador Firefox e o cliente de e-mail Thunderbird. Ilustrações de ECBp, Tatit, Indigo e Irvin (CC BY-NC-SA).

---

## Capturas de tela

Capturadas no emulador do Wear OS 4.

| | Interativo | Ambiente |
| --- | :---: | :---: |
| Redondo | <img src="screenshot/wff_round.png" alt="Redondo · Interativo" width="220" /> | <img src="screenshot/wff_round_ambient.png" alt="Redondo · Ambiente" width="220" /> |
| Quadrado | <img src="screenshot/wff_square.png" alt="Quadrado · Interativo" width="220" /> | <img src="screenshot/wff_square_ambient.png" alt="Quadrado · Ambiente" width="220" /> |

## Recursos

- **Hora no formato 24 horas** com uma sombra suave.
- **Nível da bateria** no canto inferior direito.
- **Layouts redondo e quadrado**: o relógio escolhe o que combina com a tela dele.
- **Modo ambiente**: ilustração em preto e branco pontilhada, que mantém a tela quase toda escura.
- **Nenhum código no relógio**: escrito em Watch Face Format e desenhado pelo sistema, o que economiza bateria.

## Download

Disponível no Google Play para relógios com Wear OS 4 ou mais recente.

<a href="https://play.google.com/store/apps/details?id=com.johnnyworks.foxmosawatchface"><img src="screenshot/play.png" alt="Disponível no Google Play" /></a>

## Requisitos

- Um relógio com **Wear OS 4** (API 33) ou mais recente.
- Para compilar: **Android Studio** com Android SDK 36 e JDK 17 ou mais recente (o JDK incluído no Android Studio funciona).

## Compilar e instalar

1. Clone o repositório.

   ```sh
   git clone git@github.com:j796160836/FoxmosaWatchFace-AndroidWear.git
   ```

2. Abra o projeto no Android Studio.
3. Conecte o relógio de uma destas formas:
   - USB
   - Depuração por Wi-Fi (**Configurações → Opções do desenvolvedor** no relógio)
   - Bluetooth, com o script [ConnectDebugWear.sh](https://gist.github.com/j796160836/9b135a8de4c44846fd82)
4. Instale o módulo `wear`.

   ```sh
   ./gradlew :wear:installDebug
   ```

   Para executá-lo pelo Android Studio, abra a configuração de execução de `wear` e defina **Launch Options → Launch** como **Nothing**, porque o mostrador não tem nenhuma activity.
5. No relógio, toque e mantenha pressionado o mostrador atual e escolha **Foxmosa MozTW**.

## Validar o mostrador

A compilação verifica o XML do mostrador com o [validador do Watch Face Format](https://github.com/google/watchface) do Google. Um arquivo inválido faz a compilação falhar.

```sh
./gradlew test                    # também executa a validação
./gradlew :wear:validateWatchFace # somente a validação
```

O relatório é salvo em `wear/build/reports/wff-validation/report.txt`.

## Estrutura do projeto

| Caminho | Descrição |
| --- | --- |
| `wear/src/main/res/raw/watchface.xml` | Layout do mostrador redondo |
| `wear/src/main/res/raw/watchface_rect.xml` | Layout do mostrador quadrado |
| `wear/src/main/res/xml/watch_face_shapes.xml` | Escolhe o layout de acordo com o formato da tela |
| `wear/src/main/res/drawable-nodpi/` | Fundos e imagem de prévia |
| `app/` | App complementar para celular (provisório) |
| `tools/wff-validator/` | Validador do Watch Face Format do Google, usado na compilação |

## Licença

- Código-fonte: [Licença MIT](LICENSE).
- Ilustrações do Foxmosa (imagens em `wear/src/main/res/drawable-nodpi/` e `screenshot/`): © ECBp, Tatit, Indigo e Irvin, sob licença CC BY-NC-SA. Elas não são cobertas pela Licença MIT.
- `tools/wff-validator/`: © Google, sob a [Apache License 2.0](tools/wff-validator/LICENSE.txt).

Copyright (c) 2015-2026 JohnnyWorks-TW

## Projetos relacionados

- [FoxmosaWatchFace (Android Wear)](https://github.com/j796160836/FoxmosaWatchFace-AndroidWear) — este projeto
- [FoxmosaWatchFace (Pebble)](https://github.com/j796160836/FoxmosaWatchFace-Pebble)
- [FirefoxWatchFace (Pebble)](https://github.com/j796160836/FirefoxWatchFace-Pebble)
