# Voxeliver | Java and Netty voxel game server

[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)

Voxeliver is the dedicated multiplayer server for the Voxelite ecosystem. It runs a headless world, maintains player sessions, streams chunks and synchronizes block edits using the Voxeliver protocol. OpenCraft provides a desktop client and a server entry point with game-specific block properties and players.

## Build and test

Check out a compatible [Voxelite](https://github.com/archan0621/voxelite) revision in `../voxelite`. Use JDK 21 and the checked-in Gradle Wrapper.

```bash
./gradlew test
```

Voxeliver `9b6d622` was verified with Voxelite `53781fa`.

## Run a dedicated server

Follow [OpenCraft's setup](https://github.com/archan0621/Opencraft#build-from-source), then run `./gradlew runServer` from the OpenCraft checkout. The default port is `25565` and the default save directory is `voxeliver/saves/server-world/`. Use a compatible OpenCraft client to connect.

To integrate your own game, start at [ServerConfig](src/main/java/kr/co/voxeliver/server/ServerConfig.java) for world path, tick rate, chunk range, player factory and block properties. [GameServer](src/main/java/kr/co/voxeliver/network/GameServer.java) starts the Netty transport.

[Multiplayer server guide](https://github.com/archan0621/voxelite/blob/main/docs/guides/multiplayer-voxel-server.md)

## Maven package

`io.github.archan0621:voxeliver:0.1.0` is the first release candidate and is pending Maven Central publication. The package targets Java 17 and brings in Voxelite transitively. See the [release guide](https://github.com/archan0621/voxelite/blob/main/docs/release-and-discovery.md) to build and consume a locally staged copy.

## License

Voxeliver's project-authored source code is licensed under the [Apache License, Version 2.0 (Apache-2.0)](LICENSE).

See [NOTICE](NOTICE) for project attribution and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for third-party terms.
