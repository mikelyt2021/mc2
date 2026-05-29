/**
 * Sheep entity with wool color variant.
 */
public class SheepEntity extends AnimalEntity {
    /** Wool color metadata. */
    public int color;

    /**
     * Creates a sheep.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public SheepEntity(double x, double y, double z) {
        super(x, y, z, 4);
    }
}
