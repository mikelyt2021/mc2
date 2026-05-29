import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Heads-up display for crosshair, hotbar, health, hunger, XP, and debug data.
 */
public class HUD {
    /**
     * Renders the HUD.
     *
     * @param g graphics
     * @param game game
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, Game game, int w, int h) {
        g.setColor(Color.WHITE);
        g.drawLine(w / 2 - 8, h / 2, w / 2 + 8, h / 2);
        g.drawLine(w / 2, h / 2 - 8, w / 2, h / 2 + 8);
        int start = w / 2 - 9 * 22 / 2;
        for (int i = 0; i < 9; i++) {
            g.setColor(i == game.player.hotbar.selected() ? new Color(230, 230, 230, 210) : new Color(80, 80, 80, 180));
            g.fillRect(start + i * 22, h - 36, 22, 22);
            g.setColor(Color.BLACK);
            g.drawRect(start + i * 22, h - 36, 22, 22);
            ItemStack stack = game.player.inventory.get(i);
            if (!stack.isEmpty()) {
                g.setColor(stack.block == null ? Color.WHITE : stack.block.color);
                g.fillRect(start + i * 22 + 5, h - 31, 12, 12);
                Font.draw(g, String.valueOf(stack.count), start + i * 22 + 2, h - 14, 1, Color.WHITE);
            }
        }
        for (int i = 0; i < 10; i++) {
            g.setColor(i * 2 < game.player.health ? Color.RED : Color.DARK_GRAY);
            g.fillOval(start + i * 12, h - 58, 9, 9);
            g.setColor(i * 2 < game.player.hunger ? new Color(190, 120, 40) : Color.DARK_GRAY);
            g.fillOval(start + 120 + i * 12, h - 58, 9, 9);
        }
        g.setColor(Color.DARK_GRAY);
        g.fillRect(start, h - 45, 198, 4);
        g.setColor(Color.GREEN);
        g.fillRect(start, h - 45, Math.min(198, game.player.xp % 100 * 2), 4);
        Font.draw(g, String.valueOf(game.player.level), w / 2 - 4, h - 54, 1, Color.GREEN);
        ItemStack selected = game.player.hotbar.selectedStack();
        if (!selected.isEmpty()) {
            Font.draw(g, selected.displayName(), w / 2 - selected.displayName().length() * 3, h - 74, 1, Color.WHITE);
        }
        if (game.showDebug) {
            Font.draw(g, "FPS:" + game.fps + " TPS:" + game.tps, 8, 8, 1, Color.WHITE);
            Font.draw(g, "XYZ:" + (int) game.player.x + " " + (int) game.player.y + " " + (int) game.player.z, 8, 20, 1, Color.WHITE);
            Font.draw(g, "BIOME:" + game.world.biomeAt((int) game.player.x, (int) game.player.z).name(), 8, 32, 1, Color.WHITE);
        }
    }
}
