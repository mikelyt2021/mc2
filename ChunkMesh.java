import java.util.ArrayList;
import java.util.List;

/**
 * Greedy-style chunk mesh data with face culling.
 */
public class ChunkMesh {
    /**
     * Mesh face.
     */
    public static class Face {
        /** Block x. */
        public int x;
        /** Block y. */
        public int y;
        /** Block z. */
        public int z;
        /** Direction. */
        public int dir;
        /** Block. */
        public Block block;
        /** Cached render sort distance. */
        public double sortDistance;
    }

    /** Opaque faces. */
    public final List<Face> opaque = new ArrayList<>();
    /** Transparent faces. */
    public final List<Face> transparent = new ArrayList<>();

    /**
     * Rebuilds a mesh for a chunk.
     *
     * @param world world
     * @param chunk chunk
     */
    public void rebuild(World world, Chunk chunk) {
        opaque.clear();
        transparent.clear();
        int bx = chunk.cx * 16;
        int bz = chunk.cz * 16;
        int[][] dirs = {{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                for (int y = 0; y < 256; y++) {
                    Block b = chunk.get(x, y, z);
                    if (b == Block.AIR) continue;
                    for (int d = 0; d < dirs.length; d++) {
                        Block n = world.getBlock(bx + x + dirs[d][0], y + dirs[d][1], bz + z + dirs[d][2]);
                        if (n == Block.AIR || !n.opaque || (!b.opaque && n != b)) {
                            Face f = new Face();
                            f.x = bx + x;
                            f.y = y;
                            f.z = bz + z;
                            f.dir = d;
                            f.block = b;
                            (b.opaque ? opaque : transparent).add(f);
                        }
                    }
                }
            }
        }
        chunk.meshDirty = false;
    }
}
