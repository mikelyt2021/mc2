import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Flood-fill sky and block light engine.
 */
public class LightEngine {
    /**
     * Recalculates light for a chunk.
     *
     * @param world world
     * @param chunk chunk
     */
    public void recalculate(World world, Chunk chunk) {
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int sky = 15;
                for (int y = 255; y >= 0; y--) {
                    Block b = chunk.get(x, y, z);
                    if (b.opaque) sky = 0;
                    int block = b.lightEmission;
                    chunk.setLight(x, y, z, (byte) ((sky << 4) | block));
                }
            }
        }
        Queue<int[]> q = new ArrayDeque<>();
        for (int x = 0; x < 16; x++) for (int z = 0; z < 16; z++) for (int y = 0; y < 256; y++) {
            int bl = chunk.getLight(x, y, z) & 15;
            if (bl > 1) q.add(new int[]{x, y, z, bl});
        }
        int[][] dirs = {{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
        while (!q.isEmpty()) {
            int[] n = q.remove();
            if (n[3] <= 1) continue;
            for (int[] d : dirs) {
                int x = n[0] + d[0], y = n[1] + d[1], z = n[2] + d[2];
                if (x < 0 || x >= 16 || y < 0 || y >= 256 || z < 0 || z >= 16) continue;
                if (chunk.get(x, y, z).opaque) continue;
                int old = chunk.getLight(x, y, z) & 15;
                int next = n[3] - 1;
                if (next > old) {
                    int sky = (chunk.getLight(x, y, z) >> 4) & 15;
                    chunk.setLight(x, y, z, (byte) ((sky << 4) | next));
                    q.add(new int[]{x, y, z, next});
                }
            }
        }
    }

    /**
     * Gets combined light.
     *
     * @param chunk chunk
     * @param x x
     * @param y y
     * @param z z
     * @return light 0..15
     */
    public int combined(Chunk chunk, int x, int y, int z) {
        int l = chunk.getLight(x, y, z);
        return Math.max((l >> 4) & 15, l & 15);
    }
}
