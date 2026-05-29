/**
 * Base entity with position, velocity, and bounds.
 */
public class Entity {
    /** Position x. */
    public double x;
    /** Position y. */
    public double y;
    /** Position z. */
    public double z;
    /** Velocity x. */
    public double vx;
    /** Velocity y. */
    public double vy;
    /** Velocity z. */
    public double vz;
    /** Width. */
    public double width = 0.6;
    /** Height. */
    public double height = 1.8;
    /** Alive flag. */
    public boolean alive = true;
    /** On ground flag. */
    public boolean onGround;

    /**
     * Creates an entity.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public Entity(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Updates the entity.
     *
     * @param game game
     */
    public void update(Game game) {
        vy = Math.max(vy - 32.0 / 20.0, -78);
        game.physics.move(game.world, this, 1.0 / 20.0);
    }

    /**
     * Returns the bounding box.
     *
     * @return box
     */
    public MathUtils.AABB bounds() {
        double hw = width / 2.0;
        return new MathUtils.AABB(x - hw, y, z - hw, x + hw, y + height, z + hw);
    }

    /**
     * Applies damage.
     *
     * @param amount damage
     */
    public void damage(double amount) {
        alive = false;
    }
}
