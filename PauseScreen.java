import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Pause menu.
 */
public class PauseScreen {
    /**
     * Renders the pause screen.
     *
     * @param g graphics
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, int w, int h) {
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, 0, w, h);
        Font.draw(g, "MINECLONE", w / 2 - 90, h / 2 - 100, 4, Color.WHITE);
        button(g, w / 2 - 90, h / 2 - 30, "RESUME");
        button(g, w / 2 - 90, h / 2 + 15, "OPTIONS");
        button(g, w / 2 - 90, h / 2 + 60, "SAVE AND QUIT");
    }

    private void button(Graphics2D g, int x, int y, String text) {
        g.setColor(new Color(70, 70, 70));
        g.fillRect(x, y, 180, 32);
        g.setColor(Color.WHITE);
        g.drawRect(x, y, 180, 32);
        Font.draw(g, text, x + 16, y + 9, 2, Color.WHITE);
    }
}
