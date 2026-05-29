/**
 * Zombie entity with chase and attack behavior.
 */
public class ZombieEntity extends MobEntity {
    private int attackCooldown;

    /**
     * Creates a zombie.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public ZombieEntity(double x, double y, double z) {
        super(x, y, z, 20);
    }

    /**
     * Updates zombie attack behavior.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        super.update(game);
        if (attackCooldown > 0) attackCooldown--;
        double dx = game.player.x - x;
        double dz = game.player.z - z;
        if (dx * dx + dz * dz < 1.5 && attackCooldown == 0) {
            game.player.damage(2);
            attackCooldown = 20;
        }
    }
}
