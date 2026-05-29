import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Chunk manager and block access layer.
 */
public class World {
    /** World seed. */
    public final long seed;
    /** Generator. */
    public final WorldGenerator generator;
    private final Map<Long, Chunk> chunks = new HashMap<>();
    private final LightEngine lightEngine = new LightEngine();
    private final SaveManager saveManager;

    /**
     * Creates a world.
     *
     * @param seed seed
     * @param folder save folder
     */
    public World(long seed, File folder) {
        this.seed = seed;
        this.generator = new WorldGenerator(seed);
        this.saveManager = new SaveManager(folder);
    }

    /**
     * Ticks world simulation.
     *
     * @param player player
     */
    public void tick(Player player) {
        int pcx = MathUtils.floor(player.x) >> 4;
        int pcz = MathUtils.floor(player.z) >> 4;
        for (int x = pcx - 3; x <= pcx + 3; x++) {
            for (int z = pcz - 3; z <= pcz + 3; z++) {
                getChunk(x, z);
            }
        }
    }

    /**
     * Gets a chunk, lazily loading or generating it.
     *
     * @param cx chunk x
     * @param cz chunk z
     * @return chunk
     */
    public Chunk getChunk(int cx, int cz) {
        long key = key(cx, cz);
        Chunk existing = chunks.get(key);
        if (existing != null) {
            return existing;
        }
        Chunk chunk = saveManager.loadChunk(cx, cz);
        if (chunk == null) {
            chunk = new Chunk(cx, cz);
            generator.generate(chunk);
            lightEngine.recalculate(this, chunk);
        }
        chunks.put(key, chunk);
        return chunk;
    }

    /**
     * Gets loaded chunks.
     *
     * @return chunk list
     */
    public List<Chunk> loadedChunks() {
        return new ArrayList<>(chunks.values());
    }

    /**
     * Gets a block.
     *
     * @param x x
     * @param y y
     * @param z z
     * @return block
     */
    public Block getBlock(int x, int y, int z) {
        if (y < 0 || y >= Chunk.HEIGHT) {
            return y < 0 ? Block.BEDROCK : Block.AIR;
        }
        Chunk chunk = getChunk(x >> 4, z >> 4);
        return chunk.get(x & 15, y, z & 15);
    }

    /**
     * Sets a block.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param block block
     */
    public void setBlock(int x, int y, int z, Block block) {
        if (y < 0 || y >= Chunk.HEIGHT) {
            return;
        }
        Chunk chunk = getChunk(x >> 4, z >> 4);
        chunk.set(x & 15, y, z & 15, block);
        lightEngine.recalculate(this, chunk);
    }

    /**
     * Returns the surface height.
     *
     * @param x x
     * @param z z
     * @return surface y
     */
    public int surfaceHeight(int x, int z) {
        for (int y = Chunk.HEIGHT - 1; y >= 1; y--) {
            Block b = getBlock(x, y, z);
            if (b != Block.AIR && b != Block.WATER && b != Block.LAVA) {
                return y;
            }
        }
        return 1;
    }

    /**
     * Gets biome at a position.
     *
     * @param x x
     * @param z z
     * @return biome
     */
    public BiomeManager.Biome biomeAt(int x, int z) {
        return generator.biomeAt(x, z);
    }

    /**
     * Saves all loaded chunks.
     *
     * @param player player
     */
    public void save(Player player) {
        saveManager.saveLevel(seed, player);
        for (Chunk c : chunks.values()) {
            saveManager.saveChunk(c);
        }
    }

    private static long key(int x, int z) {
        return (((long) x) << 32) ^ (z & 0xffffffffL);
    }
}
