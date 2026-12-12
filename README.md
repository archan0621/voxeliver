# Voxeliver | Java and Netty voxel game server

[![Maven Central](https://img.shields.io/maven-central/v/io.github.archan0621/voxeliver)](https://central.sonatype.com/artifact/io.github.archan0621/voxeliver/0.1.0)
[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)

Voxeliver is the dedicated multiplayer server for the Voxelite ecosystem. It runs a headless world, maintains player sessions, streams chunks and synchronizes block edits using the Voxeliver protocol. OpenCraft provides a desktop client and a server entry point with game-specific block properties and players.

## Install from Maven Central

Use Java 17 or later. Add this dependency to your Gradle project.

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.archan0621:voxeliver:0.1.0")
}
```

This dependency includes Voxelite 0.1.0 transitively.

[Official documentation](https://archan0621.github.io/voxelite/) · [Getting Started, including Gradle Groovy and Maven examples](https://archan0621.github.io/voxelite/getting-started/)

## Build and test

Check out a compatible [Voxelite](https://github.com/archan0621/voxelite) revision in `../voxelite`. Use JDK 21 and the checked-in Gradle Wrapper.

```bash
./gradlew test
```

## Run a dedicated server

Follow [OpenCraft's setup](https://github.com/archan0621/Opencraft#build-from-source), then run `./gradlew runServer` from the OpenCraft checkout. The default port is `25565` and the default save directory is `voxeliver/saves/server-world/`. Use a compatible OpenCraft client to connect.

To integrate your own game, start at [ServerConfig](src/main/java/kr/co/voxeliver/server/ServerConfig.java) for world path, tick rate, chunk range, player factory and block properties. [GameServer](src/main/java/kr/co/voxeliver/network/GameServer.java) starts the Netty transport.

[Multiplayer server guide](https://github.com/archan0621/voxelite/blob/main/docs/guides/multiplayer-voxel-server.md)

## License

Voxeliver's project-authored source code is licensed under the [Apache License, Version 2.0 (Apache-2.0)](LICENSE).

See [NOTICE](NOTICE) for project attribution and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for third-party terms.
