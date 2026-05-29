import java.util.Random;

/**
 * Octave value, Perlin-style, and simplex-like procedural noise.
 */
public class NoiseGenerator {
    private final int[] perm = new int[512];

    /**
     * Creates a noise generator.
     *
     * @param seed seed
     */
    public NoiseGenerator(long seed) {
        int[] p = new int[256];
        for (int i = 0; i < 256; i++) {
            p[i] = i;
        }
        Random r = new Random(seed);
        for (int i = 255; i > 0; i--) {
            int j = r.nextInt(i + 1);
            int t = p[i];
            p[i] = p[j];
            p[j] = t;
        }
        for (int i = 0; i < 512; i++) {
            perm[i] = p[i & 255];
        }
    }

    /**
     * Computes octave noise.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param octaves octaves
     * @param scale scale
     * @return noise in roughly -1..1
     */
    public double octave(double x, double y, double z, int octaves, double scale) {
        double amp = 1;
        double sum = 0;
        double norm = 0;
        for (int i = 0; i < octaves; i++) {
            sum += perlin(x * scale, y * scale, z * scale) * amp;
            norm += amp;
            amp *= 0.5;
            scale *= 2.0;
        }
        return sum / norm;
    }

    /**
     * Computes 3D Perlin noise.
     *
     * @param x x
     * @param y y
     * @param z z
     * @return noise
     */
    public double perlin(double x, double y, double z) {
        int xi = MathUtils.floor(x) & 255;
        int yi = MathUtils.floor(y) & 255;
        int zi = MathUtils.floor(z) & 255;
        double xf = x - Math.floor(x);
        double yf = y - Math.floor(y);
        double zf = z - Math.floor(z);
        double u = fade(xf);
        double v = fade(yf);
        double w = fade(zf);
        int aaa = perm[perm[perm[xi] + yi] + zi];
        int aba = perm[perm[perm[xi] + yi + 1] + zi];
        int aab = perm[perm[perm[xi] + yi] + zi + 1];
        int abb = perm[perm[perm[xi] + yi + 1] + zi + 1];
        int baa = perm[perm[perm[xi + 1] + yi] + zi];
        int bba = perm[perm[perm[xi + 1] + yi + 1] + zi];
        int bab = perm[perm[perm[xi + 1] + yi] + zi + 1];
        int bbb = perm[perm[perm[xi + 1] + yi + 1] + zi + 1];
        double x1 = MathUtils.lerp(grad(aaa, xf, yf, zf), grad(baa, xf - 1, yf, zf), u);
        double x2 = MathUtils.lerp(grad(aba, xf, yf - 1, zf), grad(bba, xf - 1, yf - 1, zf), u);
        double y1 = MathUtils.lerp(x1, x2, v);
        x1 = MathUtils.lerp(grad(aab, xf, yf, zf - 1), grad(bab, xf - 1, yf, zf - 1), u);
        x2 = MathUtils.lerp(grad(abb, xf, yf - 1, zf - 1), grad(bbb, xf - 1, yf - 1, zf - 1), u);
        return MathUtils.lerp(y1, MathUtils.lerp(x1, x2, v), w);
    }

    /**
     * Computes simplex-like noise using skewed Perlin coordinates.
     *
     * @param x x
     * @param y y
     * @return noise
     */
    public double simplex(double x, double y) {
        double s = (x + y) * 0.366025403784;
        return perlin(x + s, y + s, (x - y) * 0.211324865405);
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6 - 15) + 10);
    }

    private static double grad(int hash, double x, double y, double z) {
        int h = hash & 15;
        double u = h < 8 ? x : y;
        double v = h < 4 ? y : h == 12 || h == 14 ? x : z;
        return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
    }
}
