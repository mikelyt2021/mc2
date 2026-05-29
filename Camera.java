/**
 * Camera position and orientation.
 */
public class Camera {
    /** X position. */
    public double x;
    /** Y position. */
    public double y;
    /** Z position. */
    public double z;
    /** Yaw in radians. */
    public double yaw;
    /** Pitch in radians. */
    public double pitch;
    /** Field of view in degrees. */
    public double fov = 70.0;

    /**
     * Creates a camera.
     */
    public Camera() {
        x = 0.5;
        y = 80.0;
        z = 0.5;
    }

    /**
     * Gets the forward vector.
     *
     * @return forward vector
     */
    public MathUtils.Vec3 forward() {
        double cp = Math.cos(pitch);
        return new MathUtils.Vec3(-Math.sin(yaw) * cp, -Math.sin(pitch), Math.cos(yaw) * cp).normalize();
    }

    /**
     * Updates this camera from a player.
     *
     * @param player player
     */
    public void follow(Player player) {
        x = player.x;
        y = player.y + 1.62;
        z = player.z;
        yaw = player.yaw;
        pitch = player.pitch;
    }

    /**
     * Creates a view matrix.
     *
     * @return matrix
     */
    public MathUtils.Mat4 viewMatrix() {
        return new MathUtils.Mat4();
    }
}
