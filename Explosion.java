/**
 * Sphere block removal and damage.
 */
public class Explosion {
    /**
     * Explodes in the world.
     *
     * @param game game
     * @param x x
     * @param y y
     * @param z z
     * @param radius radius
     */
    public void explode(Game game, double x, double y, double z, int radius) {
        int ix = MathUtils.floor(x);
        int iy = MathUtils.floor(y);
        int iz = MathUtils.floor(z);
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (dx * dx + dy * dy + dz * dz <= radius * radius) {
                        Block b = game.world.getBlock(ix + dx, iy + dy, iz + dz);
                        if (b != Block.AIR && b != Block.BEDROCK) game.world.setBlock(ix + dx, iy + dy, iz + dz, Block.AIR);
                    }
                }
            }
        }
        double px = game.player.x - x;
        double py = game.player.y - y;
        double pz = game.player.z - z;
        double d = Math.sqrt(px * px + py * py + pz * pz);
        if (d < radius * 2) game.player.damage((radius * 2 - d) * 2);
        game.particles.explosion(x, y, z);
        game.sound.explosion();
    }
}
