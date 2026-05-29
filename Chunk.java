/**
 * A 16x256x16 chunk of block and light data.
 */
public class Chunk {
    /** Chunk width. */
    public static final int SIZE = 16;
    /** Chunk height. */
    public static final int HEIGHT = 256;
    /** Chunk x coordinate. */
    public final int cx;
    /** Chunk z coordinate. */
    public final int cz;
    /** Dirty mesh flag. */
    public boolean meshDirty = true;
    /** Generated flag. */
    public boolean generated;
    private final short[] blocks = new short[SIZE * HEIGHT * SIZE];
    private final byte[] light = new byte[SIZE * HEIGHT * SIZE];

    /**
     * Creates a chunk.
     *
     * @param cx chunk x
     * @param cz chunk z
     */
    public Chunk(int cx, int cz) {
        this.cx = cx;
        this.cz = cz;
    }

    /**
     * Gets a block.
     *
     * @param x local x
     * @param y y
     * @param z local z
     * @return block
     */
    public Block get(int x, int y, int z) {
        if (y < 0 || y >= HEIGHT) {
            return Block.AIR;
        }
        return Block.byId(blocks[index(x & 15, y, z & 15)] & 0xFFFF);
    }

    /**
     * Sets a block.
     *
     * @param x local x
     * @param y y
     * @param z local z
     * @param block block
     */
    public void set(int x, int y, int z, Block block) {
        if (y < 0 || y >= HEIGHT) {
            return;
        }
        blocks[index(x & 15, y, z & 15)] = (short) block.id;
        meshDirty = true;
    }

    /**
     * Gets packed light.
     *
     * @param x local x
     * @param y y
     * @param z local z
     * @return light byte
     */
    public byte getLight(int x, int y, int z) {
        if (y < 0 || y >= HEIGHT) {
            return 0;
        }
        return light[index(x & 15, y, z & 15)];
    }

    /**
     * Sets packed light.
     *
     * @param x local x
     * @param y y
     * @param z local z
     * @param value light byte
     */
    public void setLight(int x, int y, int z, byte value) {
        if (y >= 0 && y < HEIGHT) {
            light[index(x & 15, y, z & 15)] = value;
        }
    }

    /**
     * Returns raw block data.
     *
     * @return blocks
     */
    public short[] rawBlocks() {
        return blocks;
    }

    /**
     * Returns raw light data.
     *
     * @return light
     */
    public byte[] rawLight() {
        return light;
    }

    private static int index(int x, int y, int z) {
        return (y * SIZE + z) * SIZE + x;
    }
}
