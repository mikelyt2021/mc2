/**
 * AABB collision and movement solver.
 */
public class PhysicsEngine {
    /**
     * Moves an entity while colliding with blocks.
     *
     * @param world world
     * @param entity entity
     * @param dt delta seconds
     */
    public void move(World world, Entity entity, double dt) {
        entity.onGround = false;
        moveAxis(world, entity, entity.vx * dt, 0, 0);
        moveAxis(world, entity, 0, entity.vy * dt, 0);
        moveAxis(world, entity, 0, 0, entity.vz * dt);
    }

    private void moveAxis(World world, Entity e, double dx, double dy, double dz) {
        if (dx == 0 && dy == 0 && dz == 0) {
            return;
        }
        double amount = dx + dy + dz;
        double remaining = Math.abs(amount);
        double sx = Math.signum(dx);
        double sy = Math.signum(dy);
        double sz = Math.signum(dz);
        while (remaining > 1.0E-9) {
            double step = Math.min(0.05, remaining);
            double mx = sx * step;
            double my = sy * step;
            double mz = sz * step;
            MathUtils.AABB box = e.bounds().move(mx, my, mz);
            if (collides(world, box)) {
                if (dx != 0) e.vx = 0;
                if (dy != 0) {
                    if (dy < 0) e.onGround = true;
                    e.vy = 0;
                }
                if (dz != 0) e.vz = 0;
                return;
            }
            e.x += mx;
            e.y += my;
            e.z += mz;
            remaining -= step;
        }
    }

    /**
     * Checks whether a box collides with the world.
     *
     * @param world world
     * @param box box
     * @return true if colliding
     */
    public boolean collides(World world, MathUtils.AABB box) {
        double epsilon = 1.0E-7;
        int minX = MathUtils.floor(box.minX);
        int maxX = MathUtils.floor(box.maxX - epsilon);
        int minY = MathUtils.floor(box.minY);
        int maxY = MathUtils.floor(box.maxY - epsilon);
        int minZ = MathUtils.floor(box.minZ);
        int maxZ = MathUtils.floor(box.maxZ - epsilon);
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (world.getBlock(x, y, z).collidable) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
