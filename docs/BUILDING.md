# Building from source

**Windows, easiest:** double-click `build.bat`. It downloads a portable Java 21 and Gradle 8.8 into the project folder for this
build only (so your installed Java version doesn't matter) and writes the result to `build-log.txt`.

**Any OS:** with JDK 17 or 21 and [Gradle 8.8](https://gradle.org/releases/) installed, run `gradle build`.

The jar ends up in `build/libs/`. Every push to this repo is also built by GitHub Actions; download the jar from
the **Actions** tab or the **Releases** page.

[Back to README](../README.md)
