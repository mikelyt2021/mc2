/**
 * Math primitives used by the game.
 */
public final class MathUtils {
    /** Prevents construction. */
    private MathUtils() {
    }

    /**
     * Clamps a value.
     *
     * @param v value
     * @param min minimum
     * @param max maximum
     * @return clamped value
     */
    public static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }

    /**
     * Linear interpolation.
     *
     * @param a start
     * @param b end
     * @param t amount
     * @return interpolated value
     */
    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    /**
     * Floors a double to an int.
     *
     * @param v value
     * @return floored integer
     */
    public static int floor(double v) {
        int i = (int) v;
        return v < i ? i - 1 : i;
    }

    /**
     * Three dimensional vector.
     */
    public static final class Vec3 {
        /** X coordinate. */
        public double x;
        /** Y coordinate. */
        public double y;
        /** Z coordinate. */
        public double z;

        /**
         * Creates a vector.
         *
         * @param x x
         * @param y y
         * @param z z
         */
        public Vec3(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        /**
         * Adds another vector.
         *
         * @param o other
         * @return new vector
         */
        public Vec3 add(Vec3 o) {
            return new Vec3(x + o.x, y + o.y, z + o.z);
        }

        /**
         * Subtracts another vector.
         *
         * @param o other
         * @return new vector
         */
        public Vec3 sub(Vec3 o) {
            return new Vec3(x - o.x, y - o.y, z - o.z);
        }

        /**
         * Scales the vector.
         *
         * @param s scalar
         * @return new vector
         */
        public Vec3 mul(double s) {
            return new Vec3(x * s, y * s, z * s);
        }

        /**
         * Computes dot product.
         *
         * @param o other
         * @return dot product
         */
        public double dot(Vec3 o) {
            return x * o.x + y * o.y + z * o.z;
        }

        /**
         * Computes vector length.
         *
         * @return length
         */
        public double length() {
            return Math.sqrt(dot(this));
        }

        /**
         * Normalizes the vector.
         *
         * @return normalized vector
         */
        public Vec3 normalize() {
            double l = length();
            return l < 1.0E-9 ? new Vec3(0, 0, 0) : mul(1.0 / l);
        }
    }

    /**
     * Two dimensional vector.
     */
    public static final class Vec2 {
        /** X coordinate. */
        public double x;
        /** Y coordinate. */
        public double y;

        /**
         * Creates a vector.
         *
         * @param x x
         * @param y y
         */
        public Vec2(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    /**
     * Axis-aligned bounding box.
     */
    public static final class AABB {
        /** Minimum x. */
        public double minX;
        /** Minimum y. */
        public double minY;
        /** Minimum z. */
        public double minZ;
        /** Maximum x. */
        public double maxX;
        /** Maximum y. */
        public double maxY;
        /** Maximum z. */
        public double maxZ;

        /**
         * Creates a box.
         *
         * @param minX minimum x
         * @param minY minimum y
         * @param minZ minimum z
         * @param maxX maximum x
         * @param maxY maximum y
         * @param maxZ maximum z
         */
        public AABB(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
            this.minX = minX;
            this.minY = minY;
            this.minZ = minZ;
            this.maxX = maxX;
            this.maxY = maxY;
            this.maxZ = maxZ;
        }

        /**
         * Returns a moved box.
         *
         * @param x x offset
         * @param y y offset
         * @param z z offset
         * @return moved box
         */
        public AABB move(double x, double y, double z) {
            return new AABB(minX + x, minY + y, minZ + z, maxX + x, maxY + y, maxZ + z);
        }

        /**
         * Checks intersection.
         *
         * @param other other box
         * @return true when boxes overlap
         */
        public boolean intersects(AABB other) {
            return maxX > other.minX && minX < other.maxX && maxY > other.minY && minY < other.maxY && maxZ > other.minZ && minZ < other.maxZ;
        }
    }

    /**
     * Minimal 4x4 matrix placeholder used by renderer math.
     */
    public static final class Mat4 {
        /** Matrix values. */
        public final double[] m = new double[16];

        /**
         * Creates an identity matrix.
         */
        public Mat4() {
            for (int i = 0; i < 16; i++) {
                m[i] = i % 5 == 0 ? 1.0 : 0.0;
            }
        }
    }
}
