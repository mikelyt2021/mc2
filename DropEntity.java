/**
 * Floating item drop with bobbing and pickup.
 */
public class DropEntity extends Entity {
    /** Item stack. */
    public final ItemStack stack;
    private int age;

    /**
     * Creates a drop.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param stack stack
     */
    public DropEntity(double x, double y, double z, ItemStack stack) {
        super(x, y, z);
        this.stack = stack;
        width = 0.25;
        height = 0.25;
    }

    /**
     * Updates pickup and despawn.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        age++;
        y += Math.sin(age * 0.15) * 0.002;
        double dx = game.player.x - x;
        double dy = game.player.y + 0.9 - y;
        double dz = game.player.z - z;
        if (dx * dx + dy * dy + dz * dz < 1.2) {
            if (game.player.inventory.add(stack.copy())) {
                game.sound.pickup();
                alive = false;
            }
        }
        if (age > 20 * 60 * 5) alive = false;
        super.update(game);
    }
}
