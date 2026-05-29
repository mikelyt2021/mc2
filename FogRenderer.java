import java.awt.Color;

/**
 * Distance fog color blending.
 */
public class FogRenderer {
    /**
     * Applies fog to an RGB value.
     *
     * @param rgb color
     * @param distance distance
     * @param far far plane
     * @return fogged color
     */
    public int fog(int rgb, double distance, double far) {
        double t = MathUtils.clamp((distance - far * 0.55) / (far * 0.45), 0, 1);
        Color c = new Color(rgb, true);
        Color f = new Color(170, 205, 230);
        int r = (int) MathUtils.lerp(c.getRed(), f.getRed(), t);
        int g = (int) MathUtils.lerp(c.getGreen(), f.getGreen(), t);
        int b = (int) MathUtils.lerp(c.getBlue(), f.getBlue(), t);
        return new Color(r, g, b, c.getAlpha()).getRGB();
    }
}
