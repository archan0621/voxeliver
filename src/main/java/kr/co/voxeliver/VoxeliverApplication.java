package kr.co.voxeliver;

import kr.co.voxeliver.network.GameServer;
import kr.co.voxeliver.server.ServerConfig;

public class VoxeliverApplication {
    private static final int OPENCRAFT_WATER_BLOCK_TYPE = 6;

    public static void main(String[] args) {
        GameServer gameServer = new GameServer(ServerConfig.builder()
            .blockPropertiesProvider(blockType -> blockType >= 0 && blockType != OPENCRAFT_WATER_BLOCK_TYPE)
            .build());
        gameServer.start();
    }
}
