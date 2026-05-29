import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Per-block face rendering with shading.
 */
public class BlockRenderer {
    /**
     * Draws a projected quad.
     *
     * @param g graphics
     * @param xs x points
     * @param ys y points
     * @param block block
     * @param shade shade
     */
    public void face(Graphics2D g, int[] xs, int[] ys, Block block, double shade) {
        face(g, xs, ys, block.color, shade);
    }

    /**
     * Draws a projected quad with an explicit base color.
     *
     * @param g graphics
     * @param xs x points
     * @param ys y points
     * @param color base color
     * @param shade shade
     */
    public void face(Graphics2D g, int[] xs, int[] ys, Color color, double shade) {
        Color c = color;
        int r = (int) MathUtils.clamp(c.getRed() * shade, 0, 255);
        int gr = (int) MathUtils.clamp(c.getGreen() * shade, 0, 255);
        int b = (int) MathUtils.clamp(c.getBlue() * shade, 0, 255);
        g.setColor(new Color(r, gr, b, Math.max(80, c.getAlpha())));
        g.fillPolygon(xs, ys, 4);
        g.setColor(new Color(0, 0, 0, 18));
        g.drawPolygon(xs, ys, 4);
    }
}
