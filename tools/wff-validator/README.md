# wff-validator

`wff-validator.jar` is Google's Watch Face Format validator
(version 1.8.0-SNAPSHOT, supports format versions 1–5), from
https://github.com/google/watchface/releases (Apache License 2.0, see `LICENSE.txt`).

The `:wear:validateWatchFace` Gradle task runs it on `wear/src/main/res/raw/*.xml`.
It runs as part of `./gradlew test` and `./gradlew check`.

To update: download the new `wff-validator.jar` from the releases page, replace this file, and run `./gradlew :wear:validateWatchFace`.
