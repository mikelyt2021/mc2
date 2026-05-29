/**
 * Result of a voxel raycast.
 */
public class RaycastResult {
    /** Whether a block was hit. */
    public final boolean hit;
    /** Hit block x. */
    public final int x;
    /** Hit block y. */
    public final int y;
    /** Hit block z. */
    public final int z;
    /** Face normal x. */
    public final int nx;
    /** Face normal y. */
    public final int ny;
    /** Face normal z. */
    public final int nz;
    /** Hit point. */
    public final MathUtils.Vec3 point;

    /**
     * Creates a result.
     *
     * @param hit hit flag
     * @param x x
     * @param y y
     * @param z z
     * @param nx normal x
     * @param ny normal y
     * @param nz normal z
     * @param point hit point
     */
    public RaycastResult(boolean hit, int x, int y, int z, int nx, int ny, int nz, MathUtils.Vec3 point) {
        this.hit = hit;
        this.x = x;
        this.y = y;
        this.z = z;
        this.nx = nx;
        this.ny = ny;
        this.nz = nz;
        this.point = point;
    }
}
