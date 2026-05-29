/**
 * Passive animal base.
 */
public class AnimalEntity extends MobEntity {
    /**
     * Creates an animal.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param health health
     */
    public AnimalEntity(double x, double y, double z, double health) {
        super(x, y, z, health);
    }

    /**
     * Updates passive wandering.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        state = State.WANDER;
        super.update(game);
    }
}
