import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;

/**
 * JFrame and Canvas setup with mouse capture.
 */
public class Window {
    private static int hotbarRequest = -1;
    /** Frame. */
    public final JFrame frame;
    /** Canvas. */
    public final Canvas canvas;
    private boolean fullscreen;

    /**
     * Creates the window.
     *
     * @param game game
     * @param input input
     */
    public Window(Game game, InputHandler input) {
        frame = new JFrame("MINECLONE");
        canvas = new Canvas();
        canvas.setPreferredSize(new Dimension(854, 480));
        canvas.setFocusable(true);
        frame.setLayout(new BorderLayout());
        frame.add(canvas, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                game.requestStop();
            }
        });
        input.attach(canvas);
    }

    /**
     * Shows the window.
     */
    public void show() {
        frame.setVisible(true);
        canvas.requestFocusInWindow();
        canvas.createBufferStrategy(2);
    }

    /**
     * Toggles fullscreen.
     */
    public void toggleFullscreen() {
        GraphicsDevice device = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        fullscreen = !fullscreen;
        frame.dispose();
        frame.setUndecorated(fullscreen);
        if (fullscreen) {
            device.setFullScreenWindow(frame);
        } else {
            device.setFullScreenWindow(null);
            frame.setVisible(true);
        }
        canvas.requestFocusInWindow();
    }

    /**
     * Sets pending hotbar request.
     *
     * @param slot slot
     */
    public static void setHotbarRequest(int slot) {
        hotbarRequest = slot;
    }

    /**
     * Consumes pending hotbar request.
     *
     * @return slot or -1
     */
    public static int consumeHotbarRequest() {
        int v = hotbarRequest;
        hotbarRequest = -1;
        return v;
    }
}
