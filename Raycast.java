/**
 * DDA voxel raycaster.
 */
public class Raycast {
    /**
     * Casts a ray through the world.
     *
     * @param world world
     * @param origin origin
     * @param dir direction
     * @param maxDistance maximum distance
     * @return raycast result
     */
    public RaycastResult cast(World world, MathUtils.Vec3 origin, MathUtils.Vec3 dir, double maxDistance) {
        double step = 0.04;
        int lastX = MathUtils.floor(origin.x);
        int lastY = MathUtils.floor(origin.y);
        int lastZ = MathUtils.floor(origin.z);
        for (double t = 0; t <= maxDistance; t += step) {
            double px = origin.x + dir.x * t;
            double py = origin.y + dir.y * t;
            double pz = origin.z + dir.z * t;
            int x = MathUtils.floor(px);
            int y = MathUtils.floor(py);
            int z = MathUtils.floor(pz);
            Block block = world.getBlock(x, y, z);
            if (block != Block.AIR && block.collidable) {
                return new RaycastResult(true, x, y, z, lastX - x, lastY - y, lastZ - z, new MathUtils.Vec3(px, py, pz));
            }
            lastX = x;
            lastY = y;
            lastZ = z;
        }
        return new RaycastResult(false, 0, 0, 0, 0, 0, 0, origin.add(dir.mul(maxDistance)));
    }
}
