package kr.co.voxeliver.server;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import kr.co.voxelite.entity.PlayerView;
import kr.co.voxelite.world.World;
import kr.co.voxeliver.network.session.PlayerSession;
import kr.co.voxeliver.server.player.ServerPlayer;

class ServerPlayerRegistry {
    private final Map<Integer, ServerPlayer> playersById = new ConcurrentHashMap<>();

    public ServerPlayer login(PlayerSession session, String username, Supplier<? extends PlayerView> createPlayer, World world) {
        ServerPlayer player = playersById.computeIfAbsent(session.getPlayerId(),
            id -> new ServerPlayer(session, username, world, createPlayer.get()));
        player.touch();
        return player;
    }

    public ServerPlayer disconnect(PlayerSession session) {
        if (session == null) {
            return null;
        }
        return playersById.remove(session.getPlayerId());
    }

    public void touch(PlayerSession session) {
        ServerPlayer player = get(session);
        if (player != null) {
            player.touch();
        }
    }

    public ServerPlayer get(PlayerSession session) {
        if (session == null) {
            return null;
        }
        return playersById.get(session.getPlayerId());
    }

    public Collection<ServerPlayer> snapshot() {
        return new ArrayList<>(playersById.values());
    }

    public void clear() {
        playersById.clear();
    }

    public List<ServerPlayer> removeTimedOut(long now, long keepAliveTimeoutMillis) {
        List<ServerPlayer> removedPlayers = new ArrayList<>();
        for (ServerPlayer player : playersById.values()) {
            if (now - player.getLastHeartbeatAt() <= keepAliveTimeoutMillis) {
                continue;
            }

            if (playersById.remove(player.getPlayerId(), player)) {
                removedPlayers.add(player);
            }
        }
        return removedPlayers;
    }
}
