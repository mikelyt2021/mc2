/**
 * Biome detection and terrain surface properties.
 */
public class BiomeManager {
    /**
     * Biome kinds.
     */
    public enum Biome {
        /** Plains biome. */ PLAINS,
        /** Forest biome. */ FOREST,
        /** Desert biome. */ DESERT,
        /** Snow biome. */ SNOWY_TUNDRA,
        /** Mountains biome. */ MOUNTAINS,
        /** Ocean biome. */ OCEAN,
        /** Beach biome. */ BEACH,
        /** Swamp biome. */ SWAMP,
        /** Jungle biome. */ JUNGLE,
        /** Taiga biome. */ TAIGA
    }

    private final NoiseGenerator noise;

    /**
     * Creates a biome manager.
     *
     * @param seed seed
     */
    public BiomeManager(long seed) {
        noise = new NoiseGenerator(seed ^ 0xB10B10L);
    }

    /**
     * Gets biome at a column.
     *
     * @param x x
     * @param z z
     * @param height height
     * @return biome
     */
    public Biome biomeAt(int x, int z, int height) {
        if (height < 62) {
            return Biome.OCEAN;
        }
        if (height < 66) {
            return Biome.BEACH;
        }
        double temperature = noise.octave(x, 0, z, 3, 0.003) * 0.5 + 0.5;
        double humidity = noise.octave(x + 900, 0, z - 300, 3, 0.003) * 0.5 + 0.5;
        double erosion = noise.octave(x - 200, 0, z + 700, 2, 0.006);
        if (height > 95 || erosion > 0.62) {
            return Biome.MOUNTAINS;
        }
        if (temperature > 0.72 && humidity < 0.35) {
            return Biome.DESERT;
        }
        if (temperature < 0.25) {
            return humidity > 0.5 ? Biome.TAIGA : Biome.SNOWY_TUNDRA;
        }
        if (temperature > 0.65 && humidity > 0.72) {
            return Biome.JUNGLE;
        }
        if (humidity > 0.8) {
            return Biome.SWAMP;
        }
        if (humidity > 0.48) {
            return Biome.FOREST;
        }
        return Biome.PLAINS;
    }

    /**
     * Gets the surface block for a biome.
     *
     * @param biome biome
     * @return block
     */
    public Block surface(Biome biome) {
        switch (biome) {
            case DESERT:
            case BEACH:
                return Block.SAND;
            case SNOWY_TUNDRA:
                return Block.SNOW_BLOCK;
            case TAIGA:
                return Block.PODZOL;
            case SWAMP:
                return Block.MYCELIUM;
            case OCEAN:
                return Block.GRAVEL;
            default:
                return Block.GRASS;
        }
    }

    /**
     * Gets the subsurface block for a biome.
     *
     * @param biome biome
     * @return block
     */
    public Block subsurface(Biome biome) {
        return biome == Biome.DESERT || biome == Biome.BEACH ? Block.SANDSTONE : Block.DIRT;
    }
}
