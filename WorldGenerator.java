import java.util.Random;

/**
 * Procedural terrain pipeline with biomes, caves, ores, trees, and structures.
 */
public class WorldGenerator {
    /** Sea level. */
    public static final int SEA_LEVEL = 64;
    private final long seed;
    private final NoiseGenerator noise;
    private final BiomeManager biomes;

    /**
     * Creates a generator.
     *
     * @param seed seed
     */
    public WorldGenerator(long seed) {
        this.seed = seed;
        this.noise = new NoiseGenerator(seed);
        this.biomes = new BiomeManager(seed);
    }

    /**
     * Generates a chunk.
     *
     * @param chunk chunk
     */
    public void generate(Chunk chunk) {
        Random random = new Random(seed ^ (chunk.cx * 341873128712L) ^ (chunk.cz * 132897987541L));
        for (int lx = 0; lx < Chunk.SIZE; lx++) {
            for (int lz = 0; lz < Chunk.SIZE; lz++) {
                int wx = chunk.cx * Chunk.SIZE + lx;
                int wz = chunk.cz * Chunk.SIZE + lz;
                int h = height(wx, wz);
                BiomeManager.Biome biome = biomes.biomeAt(wx, wz, h);
                for (int y = 0; y < Chunk.HEIGHT; y++) {
                    Block block = columnBlock(wx, y, wz, h, biome);
                    if (block != Block.AIR && y < 60 && cave(wx, y, wz)) {
                        block = Block.AIR;
                    }
                    if (block == Block.STONE) {
                        block = ore(wx, y, wz, biome, block);
                    }
                    chunk.set(lx, y, lz, block);
                }
                decorateColumn(chunk, lx, h, lz, biome, random);
            }
        }
        addStructures(chunk);
        chunk.generated = true;
        chunk.meshDirty = true;
    }

    /**
     * Gets height at a world column.
     *
     * @param x x
     * @param z z
     * @return height
     */
    public int height(int x, int z) {
        double continental = noise.octave(x, 0, z, 5, 0.002);
        double erosion = noise.octave(x + 400, 0, z - 900, 4, 0.006);
        double peaks = Math.abs(noise.octave(x - 1000, 0, z + 1200, 4, 0.01));
        double base = SEA_LEVEL + continental * 28.0 - Math.max(0, erosion) * 10.0 + peaks * peaks * 38.0;
        return (int) MathUtils.clamp(base, 24, 150);
    }

    /**
     * Gets biome at a column.
     *
     * @param x x
     * @param z z
     * @return biome
     */
    public BiomeManager.Biome biomeAt(int x, int z) {
        return biomes.biomeAt(x, z, height(x, z));
    }

    private Block columnBlock(int x, int y, int z, int height, BiomeManager.Biome biome) {
        if (y == 0) {
            return Block.BEDROCK;
        }
        if (y > height) {
            return y <= SEA_LEVEL ? Block.WATER : Block.AIR;
        }
        if (y == height) {
            return biomes.surface(biome);
        }
        if (y > height - 4) {
            return biomes.subsurface(biome);
        }
        if (y < 18) {
            return Block.DEEPSLATE;
        }
        return Block.STONE;
    }

    private boolean cave(int x, int y, int z) {
        double worms = Math.abs(noise.octave(x, y * 2, z, 3, 0.035));
        double ravine = Math.abs(noise.octave(x, 0, z, 2, 0.01));
        return worms < 0.055 || (ravine < 0.018 && y > 20 && y < 58);
    }

    private Block ore(int x, int y, int z, BiomeManager.Biome biome, Block fallback) {
        double n = noise.octave(x + 33, y - 77, z + 91, 2, 0.09);
        if (y <= 16 && n > 0.72) return Block.DIAMOND_ORE;
        if (y <= 16 && n < -0.72) return Block.REDSTONE_ORE;
        if (y >= 14 && y <= 34 && n > 0.66) return Block.LAPIS_ORE;
        if (y <= 32 && n > 0.58) return Block.GOLD_ORE;
        if (y <= 64 && n < -0.55) return Block.IRON_ORE;
        if (y <= 128 && n > 0.48) return Block.COAL_ORE;
        if (biome == BiomeManager.Biome.MOUNTAINS && y >= 4 && y <= 32 && n < -0.68) return Block.EMERALD_ORE;
        return fallback;
    }

    private void decorateColumn(Chunk chunk, int lx, int h, int lz, BiomeManager.Biome biome, Random random) {
        if (h <= SEA_LEVEL || h >= Chunk.HEIGHT - 25) {
            return;
        }
        if (random.nextDouble() < treeChance(biome)) {
            tree(chunk, lx, h + 1, lz, biome, random);
        } else if (random.nextDouble() < 0.04) {
            chunk.set(lx, h + 1, lz, biome == BiomeManager.Biome.DESERT ? Block.DEAD_BUSH : Block.TALL_GRASS);
        } else if (biome == BiomeManager.Biome.DESERT && random.nextDouble() < 0.015) {
            for (int y = h + 1; y < h + 4; y++) {
                chunk.set(lx, y, lz, Block.CACTUS);
            }
        }
    }

    private double treeChance(BiomeManager.Biome biome) {
        switch (biome) {
            case FOREST:
                return 0.035;
            case JUNGLE:
                return 0.045;
            case TAIGA:
                return 0.03;
            case PLAINS:
                return 0.006;
            default:
                return 0.0;
        }
    }

    private void tree(Chunk c, int x, int y, int z, BiomeManager.Biome biome, Random r) {
        int height = biome == BiomeManager.Biome.JUNGLE ? 12 + r.nextInt(9) : biome == BiomeManager.Biome.TAIGA ? 8 + r.nextInt(5) : 5 + r.nextInt(3);
        Block log = biome == BiomeManager.Biome.JUNGLE ? Block.JUNGLE_LOG : biome == BiomeManager.Biome.TAIGA ? Block.SPRUCE_LOG : Block.OAK_LOG;
        Block leaves = biome == BiomeManager.Biome.JUNGLE ? Block.JUNGLE_LEAVES : biome == BiomeManager.Biome.TAIGA ? Block.SPRUCE_LEAVES : Block.OAK_LEAVES;
        for (int i = 0; i < height && y + i < Chunk.HEIGHT; i++) {
            c.set(x, y + i, z, log);
        }
        int radius = biome == BiomeManager.Biome.TAIGA ? 3 : 2;
        for (int yy = y + height - 3; yy <= y + height + 1; yy++) {
            int rr = biome == BiomeManager.Biome.TAIGA ? Math.max(1, radius - (yy - (y + height - 3)) / 2) : radius;
            for (int dx = -rr; dx <= rr; dx++) {
                for (int dz = -rr; dz <= rr; dz++) {
                    if (x + dx >= 0 && x + dx < 16 && z + dz >= 0 && z + dz < 16 && dx * dx + dz * dz <= rr * rr + 1) {
                        c.set(x + dx, yy, z + dz, leaves);
                    }
                }
            }
        }
    }

    private void addStructures(Chunk c) {
        if (Math.floorMod(c.cx, 19) == 0 && Math.floorMod(c.cz, 19) == 0) {
            int y = height(c.cx * 16 + 8, c.cz * 16 + 8);
            for (int x = 4; x < 12; x++) for (int z = 4; z < 12; z++) c.set(x, y + 1, z, Block.OAK_PLANKS);
            for (int x = 4; x < 12; x++) for (int yy = y + 2; yy < y + 6; yy++) {
                c.set(x, yy, 4, Block.OAK_PLANKS);
                c.set(x, yy, 11, Block.OAK_PLANKS);
            }
            for (int z = 4; z < 12; z++) for (int yy = y + 2; yy < y + 6; yy++) {
                c.set(4, yy, z, Block.OAK_PLANKS);
                c.set(11, yy, z, Block.OAK_PLANKS);
            }
            for (int x = 3; x < 13; x++) for (int z = 3; z < 13; z++) c.set(x, y + 6, z, Block.SPRUCE_PLANKS);
            c.set(8, y + 2, 4, Block.DOOR);
            c.set(7, y + 2, 7, Block.CHEST);
        }
        if (Math.floorMod(c.cx + 7, 29) == 0 && Math.floorMod(c.cz - 3, 29) == 0) {
            for (int x = 5; x < 11; x++) for (int z = 5; z < 11; z++) for (int y = 24; y < 30; y++) {
                boolean wall = x == 5 || x == 10 || z == 5 || z == 10 || y == 24 || y == 29;
                c.set(x, y, z, wall ? Block.MOSSY_STONE_BRICKS : Block.AIR);
            }
            c.set(8, 25, 8, Block.SPAWNER);
            c.set(7, 25, 7, Block.CHEST);
        }
    }
}
