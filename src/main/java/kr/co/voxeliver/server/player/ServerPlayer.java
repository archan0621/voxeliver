package kr.co.voxeliver.server.player;

import com.badlogic.gdx.math.Vector3;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kr.co.voxelite.entity.DefaultPlayerBody;
import kr.co.voxelite.entity.PlayerView;
import kr.co.voxelite.physics.PhysicsBody;
import kr.co.voxelite.physics.PhysicsSystem;
import kr.co.voxelite.world.ChunkCoord;
import kr.co.voxelite.world.World;
import kr.co.voxeliver.network.session.PlayerSession;

public class ServerPlayer {
    private final int playerId;
    private final String username;
    private final PlayerSession session;
    private final PlayerView player;
    private final PhysicsSystem physics;
    private final Set<ChunkCoord> loadedChunks = ConcurrentHashMap.newKeySet();

    private volatile long lastHeartbeatAt;
    private volatile int lastProcessedMoveSequence;

    public ServerPlayer(PlayerSession session, String username, Vector3 spawnPosition, World world) {
        this(session, username, world, new DefaultPlayerBody(spawnPosition));
    }

    public ServerPlayer(PlayerSession session, String username, World world, PlayerView player) {
        this.playerId = session.getPlayerId();
        this.username = username;
        this.session = session;
        this.player = player;
        this.physics = new PhysicsSystem(world);
        touch();
    }

    public void tick(float delta) {
        physics.update(getPlayer(), delta);
    }

    public void touch() {
        lastHeartbeatAt = System.currentTimeMillis();
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getUsername() {
        return username;
    }

    public PlayerSession getSession() {
        return session;
    }

    public PhysicsBody getPlayer() {
        return player.getBody();
    }

    public Vector3 getEyePosition() {
        return player.getEyePosition();
    }

    public PhysicsSystem getPhysics() {
        return physics;
    }

    public long getLastHeartbeatAt() {
        return lastHeartbeatAt;
    }

    public boolean rememberChunk(ChunkCoord coord) {
        return loadedChunks.add(coord);
    }

    public boolean forgetChunk(ChunkCoord coord) {
        return loadedChunks.remove(coord);
    }

    public Set<ChunkCoord> getLoadedChunksSnapshot() {
        return new HashSet<>(loadedChunks);
    }

    public int getLastProcessedMoveSequence() {
        return lastProcessedMoveSequence;
    }

    public void setLastProcessedMoveSequence(int lastProcessedMoveSequence) {
        this.lastProcessedMoveSequence = lastProcessedMoveSequence;
    }
}
