/**
 * Creeper entity with chase, fuse, and explosion behavior.
 */
public class CreperEntity extends MobEntity {
    private int fuse;

    /**
     * Creates a creeper.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public CreperEntity(double x, double y, double z) {
        super(x, y, z, 20);
        height = 1.7;
    }

    /**
     * Updates creeper fuse logic.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        super.update(game);
        double dx = game.player.x - x;
        double dz = game.player.z - z;
        double d = Math.sqrt(dx * dx + dz * dz);
        if (d <= 3.0) {
            fuse++;
            if (fuse == 1) game.sound.creeper();
            if (fuse >= 30) {
                new Explosion().explode(game, x, y + 0.5, z, 4);
                alive = false;
            }
        } else {
            fuse = Math.max(0, fuse - 2);
        }
    }
}
