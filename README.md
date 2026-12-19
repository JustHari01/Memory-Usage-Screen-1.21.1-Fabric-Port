# Memory Usage Screen (UNOFFICIAL)

A Fabric 1.21.1 compatibility port of [Memory Usage Screen by MORIMORI0317](https://github.com/MORIMORI0317/MemoryUsageScreen).

Displays JVM memory usage on loading screens and in the HUD. Hold U to show the memory bar in game. The key can be rebound in controls. Cloth Config and Mod Menu are optional for configuration.

## Requirements

Minecraft Java 1.21.1, Fabric Loader 0.16.14 or newer, Fabric API and Java 21. Client only.

## Build

Run `./gradlew build` with Java 21. The remapped JAR is in `build/libs`.

## Attribution and license

Original code and icon by the upstream project contributors. The upstream LGPLv3 license is included in `LICENSE` and its incorporated GPLv3 text in `LICENSE-GPL-3.0`. This independent port is not endorsed by the original author.

## Verification

The Gradle build and isolated Fabric client class-loading and mixin probe passed. Visual rendering, key interaction and the optional configuration screen remain unverified in a launched game.

AI assistance was used for compatibility changes and release documentation.
