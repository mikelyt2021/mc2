import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Day and night sky renderer.
 */
public class SkyRenderer {
    /**
     * Renders the sky gradient with sun, moon, and stars.
     *
     * @param g graphics
     * @param w width
     * @param h height
     * @param ticks world ticks
     */
    public void render(Graphics2D g, int w, int h, long ticks) {
        double day = (ticks % 24000) / 24000.0;
        double light = Math.max(0.15, Math.sin(day * Math.PI * 2 - Math.PI / 2) * 0.5 + 0.5);
        Color top = blend(new Color(8, 12, 35), new Color(90, 165, 235), light);
        Color bottom = blend(new Color(30, 25, 45), new Color(190, 220, 255), light);
        for (int y = 0; y < h; y++) {
            double t = y / (double) h;
            g.setColor(blend(top, bottom, t));
            g.drawLine(0, y, w, y);
        }
        int sx = (int) (w * (0.5 + Math.cos(day * Math.PI * 2) * 0.4));
        int sy = (int) (h * (0.55 - Math.sin(day * Math.PI * 2) * 0.45));
        g.setColor(light > 0.35 ? new Color(255, 235, 120) : new Color(220, 225, 240));
        g.fillOval(sx - 18, sy - 18, 36, 36);
        if (light < 0.3) {
            g.setColor(Color.WHITE);
            for (int i = 0; i < 80; i++) {
                int x = (i * 97) % Math.max(1, w);
                int y = (i * 47) % Math.max(1, h / 2);
                g.fillRect(x, y, 1, 1);
            }
        }
    }

    private static Color blend(Color a, Color b, double t) {
        return new Color((int) MathUtils.lerp(a.getRed(), b.getRed(), t), (int) MathUtils.lerp(a.getGreen(), b.getGreen(), t), (int) MathUtils.lerp(a.getBlue(), b.getBlue(), t));
    }
}
