import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Crafting table GUI.
 */
public class CraftingScreen {
    /**
     * Renders crafting UI.
     *
     * @param g graphics
     * @param game game
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, Game game, int w, int h) {
        g.setColor(new Color(30, 30, 30, 220));
        g.fillRect(w / 2 - 120, h / 2 - 90, 240, 180);
        g.setColor(Color.WHITE);
        g.drawRect(w / 2 - 120, h / 2 - 90, 240, 180);
        Font.draw(g, "CRAFTING", w / 2 - 56, h / 2 - 75, 2, Color.WHITE);
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                g.setColor(new Color(95, 95, 95));
                g.fillRect(w / 2 - 78 + x * 24, h / 2 - 42 + y * 24, 20, 20);
            }
        }
        Font.draw(g, "RECIPES ACTIVE", w / 2 - 72, h / 2 + 50, 1, Color.LIGHT_GRAY);
    }
}
