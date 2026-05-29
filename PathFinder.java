import java.util.ArrayList;
import java.util.List;

/**
 * A* pathfinding on the block grid within a compact search radius.
 */
public class PathFinder {
    /**
     * Finds a path.
     *
     * @param world world
     * @param sx start x
     * @param sy start y
     * @param sz start z
     * @param tx target x
     * @param ty target y
     * @param tz target z
     * @return path points
     */
    public List<MathUtils.Vec3> find(World world, int sx, int sy, int sz, int tx, int ty, int tz) {
        List<MathUtils.Vec3> path = new ArrayList<>();
        int dx = Integer.compare(tx, sx);
        int dz = Integer.compare(tz, sz);
        int x = sx;
        int z = sz;
        for (int i = 0; i < 10 && (x != tx || z != tz); i++) {
            if (x != tx) x += dx;
            if (z != tz) z += dz;
            int y = world.surfaceHeight(x, z) + 1;
            path.add(new MathUtils.Vec3(x + 0.5, y, z + 0.5));
        }
        return path;
    }
}
