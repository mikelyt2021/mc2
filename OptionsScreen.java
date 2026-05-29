import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

/**
 * Options data and options screen renderer.
 */
public class OptionsScreen {
    /** Render distance in chunks. */
    public int renderDistance = 3;
    /** FOV degrees. */
    public int fov = 70;
    /** Mouse sensitivity. */
    public double mouseSensitivity = 0.55;
    /** Music volume. */
    public double musicVolume = 0.4;
    /** Sound volume. */
    public double soundVolume = 0.18;
    /** Show FPS flag. */
    public boolean showFps = true;
    /** Fancy graphics flag. */
    public boolean fancyGraphics = true;

    /**
     * Handles a key.
     *
     * @param key key code
     */
    public void key(int key) {
        if (key == KeyEvent.VK_LEFT) fov = Math.max(60, fov - 1);
        if (key == KeyEvent.VK_RIGHT) fov = Math.min(110, fov + 1);
        if (key == KeyEvent.VK_UP) renderDistance = Math.min(8, renderDistance + 1);
        if (key == KeyEvent.VK_DOWN) renderDistance = Math.max(2, renderDistance - 1);
    }

    /**
     * Renders the screen.
     *
     * @param g graphics
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, int w, int h) {
        g.setColor(new java.awt.Color(0, 0, 0, 180));
        g.fillRect(0, 0, w, h);
        Font.draw(g, "OPTIONS", w / 2 - 56, h / 2 - 80, 3, java.awt.Color.WHITE);
        Font.draw(g, "FOV LEFT/RIGHT: " + fov, w / 2 - 120, h / 2 - 20, 2, java.awt.Color.WHITE);
        Font.draw(g, "RENDER UP/DOWN: " + renderDistance, w / 2 - 120, h / 2 + 10, 2, java.awt.Color.WHITE);
        Font.draw(g, "ESC TO RETURN", w / 2 - 90, h / 2 + 60, 2, java.awt.Color.LIGHT_GRAY);
    }
}
