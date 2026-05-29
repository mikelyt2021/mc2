import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Full inventory GUI with mouse-oriented layout.
 */
public class InventoryScreen {
    /**
     * Renders inventory.
     *
     * @param g graphics
     * @param game game
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, Game game, int w, int h) {
        panel(g, w / 2 - 150, h / 2 - 100, 300, 200, "INVENTORY");
        for (int i = 0; i < 36; i++) {
            int x = w / 2 - 99 + (i % 9) * 22;
            int y = h / 2 - 52 + (i / 9) * 22;
            slot(g, x, y, game.player.inventory.get(i));
        }
    }

    private void panel(Graphics2D g, int x, int y, int ww, int hh, String title) {
        g.setColor(new Color(30, 30, 30, 220));
        g.fillRect(x, y, ww, hh);
        g.setColor(Color.WHITE);
        g.drawRect(x, y, ww, hh);
        Font.draw(g, title, x + 12, y + 12, 2, Color.WHITE);
    }

    private void slot(Graphics2D g, int x, int y, ItemStack stack) {
        g.setColor(new Color(95, 95, 95));
        g.fillRect(x, y, 20, 20);
        if (!stack.isEmpty()) {
            g.setColor(stack.block == null ? Color.WHITE : stack.block.color);
            g.fillRect(x + 4, y + 4, 12, 12);
            Font.draw(g, String.valueOf(stack.count), x + 1, y + 13, 1, Color.WHITE);
        }
    }
}
