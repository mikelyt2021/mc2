import java.awt.AWTException;
import java.awt.Canvas;
import java.awt.Cursor;
import java.awt.Image;
import java.awt.Point;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Set;

/**
 * Keyboard and mouse input handler with bindings.
 */
public class InputHandler implements KeyListener, MouseListener, MouseMotionListener, MouseWheelListener {
    /** Forward state. */
    public boolean forward;
    /** Back state. */
    public boolean back;
    /** Left state. */
    public boolean left;
    /** Right state. */
    public boolean right;
    /** Jump state. */
    public boolean jump;
    /** Sneak state. */
    public boolean sneak;
    /** Sprint state. */
    public boolean sprint;
    /** Break button. */
    public boolean breaking;
    /** Place button. */
    public boolean placing;
    /** Pick button. */
    public boolean picking;
    /** Inventory toggle requested. */
    public boolean inventoryPressed;
    /** Pause toggle requested. */
    public boolean pausePressed;
    /** Debug toggle requested. */
    public boolean debugPressed;
    /** Fullscreen toggle requested. */
    public boolean fullscreenPressed;
    /** Drop requested. */
    public boolean dropPressed;
    /** Chat requested. */
    public boolean chatPressed;
    /** Options requested. */
    public boolean optionsPressed;
    private final Set<Integer> keys = new HashSet<>();
    private int mouseDX;
    private int mouseDY;
    private int wheel;
    private int optionKey;
    private boolean flyToggle;
    private long lastForwardPress;
    private long lastJumpPress;
    private boolean doubleForward;
    private Canvas canvas;
    private Robot robot;
    private boolean captured;
    private boolean ignoreWarp;

    /**
     * Attaches input to a canvas.
     *
     * @param canvas canvas
     */
    public void attach(Canvas canvas) {
        this.canvas = canvas;
        canvas.addKeyListener(this);
        canvas.addMouseListener(this);
        canvas.addMouseMotionListener(this);
        canvas.addMouseWheelListener(this);
        try {
            robot = new Robot();
        } catch (AWTException ex) {
            robot = null;
        }
    }

    /**
     * Captures or releases mouse look.
     *
     * @param captured captured flag
     */
    public void setCaptured(boolean captured) {
        this.captured = captured;
        mouseDX = 0;
        mouseDY = 0;
        ignoreWarp = true;
        updateCursor();
        centerMouse();
    }

    /**
     * Updates key states.
     */
    public void tick() {
        forward = keys.contains(KeyEvent.VK_W);
        back = keys.contains(KeyEvent.VK_S);
        left = keys.contains(KeyEvent.VK_A);
        right = keys.contains(KeyEvent.VK_D);
        jump = keys.contains(KeyEvent.VK_SPACE);
        sneak = keys.contains(KeyEvent.VK_SHIFT);
        sprint = keys.contains(KeyEvent.VK_CONTROL);
    }

    /**
     * Consumes mouse dx.
     *
     * @return delta
     */
    public int consumeMouseDX() {
        int v = mouseDX;
        mouseDX = 0;
        return v;
    }

    /**
     * Consumes mouse dy.
     *
     * @return delta
     */
    public int consumeMouseDY() {
        int v = mouseDY;
        mouseDY = 0;
        return v;
    }

    /**
     * Consumes mouse wheel.
     *
     * @return wheel delta
     */
    public int consumeWheel() {
        int v = wheel;
        wheel = 0;
        return v;
    }

    /**
     * Consumes the latest options key press.
     *
     * @return key code or 0
     */
    public int consumeOptionKey() {
        int v = optionKey;
        optionKey = 0;
        return v;
    }

    /**
     * Consumes fly toggle.
     *
     * @return true if toggled
     */
    public boolean consumeFlyToggle() {
        boolean v = flyToggle;
        flyToggle = false;
        return v;
    }

    /**
     * Returns and clears double-forward state.
     *
     * @return true if detected
     */
    public boolean doubleTapForward() {
        boolean v = doubleForward;
        doubleForward = false;
        return v;
    }

    /**
     * Handles key typed.
     *
     * @param e event
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }

    /**
     * Handles key pressed.
     *
     * @param e event
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if (!keys.contains(e.getKeyCode()) && e.getKeyCode() == KeyEvent.VK_W) {
            long now = System.currentTimeMillis();
            doubleForward = now - lastForwardPress < 300;
            lastForwardPress = now;
        }
        if (!keys.contains(e.getKeyCode()) && e.getKeyCode() == KeyEvent.VK_SPACE) {
            long now = System.currentTimeMillis();
            flyToggle = now - lastJumpPress < 300;
            lastJumpPress = now;
        }
        keys.add(e.getKeyCode());
        if (e.getKeyCode() >= KeyEvent.VK_1 && e.getKeyCode() <= KeyEvent.VK_9) {
            Window.setHotbarRequest(e.getKeyCode() - KeyEvent.VK_1);
        }
        if (e.getKeyCode() == KeyEvent.VK_E) inventoryPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) pausePressed = true;
        if (e.getKeyCode() == KeyEvent.VK_F3) debugPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_F11) fullscreenPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_Q) dropPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_T) chatPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_O) optionsPressed = true;
        if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_DOWN) {
            optionKey = e.getKeyCode();
        }
    }

    /**
     * Handles key released.
     *
     * @param e event
     */
    @Override
    public void keyReleased(KeyEvent e) {
        keys.remove(e.getKeyCode());
    }

    /**
     * Handles mouse clicked.
     *
     * @param e event
     */
    @Override
    public void mouseClicked(MouseEvent e) {
    }

    /**
     * Handles mouse pressed.
     *
     * @param e event
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if (!captured && canvas != null) {
            setCaptured(true);
            canvas.requestFocusInWindow();
        }
        if (e.getButton() == MouseEvent.BUTTON1) breaking = true;
        if (e.getButton() == MouseEvent.BUTTON3) placing = true;
        if (e.getButton() == MouseEvent.BUTTON2) picking = true;
    }

    /**
     * Handles mouse released.
     *
     * @param e event
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) breaking = false;
        if (e.getButton() == MouseEvent.BUTTON3) placing = false;
        if (e.getButton() == MouseEvent.BUTTON2) picking = false;
    }

    /**
     * Handles mouse enter.
     *
     * @param e event
     */
    @Override
    public void mouseEntered(MouseEvent e) {
    }

    /**
     * Handles mouse exit.
     *
     * @param e event
     */
    @Override
    public void mouseExited(MouseEvent e) {
    }

    /**
     * Handles mouse drag.
     *
     * @param e event
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        mouseMoved(e);
    }

    /**
     * Handles mouse motion.
     *
     * @param e event
     */
    @Override
    public void mouseMoved(MouseEvent e) {
        if (!captured || canvas == null || robot == null) {
            return;
        }
        Point center = centerPoint();
        int dx = e.getXOnScreen() - center.x;
        int dy = e.getYOnScreen() - center.y;
        if (ignoreWarp && Math.abs(dx) <= 2 && Math.abs(dy) <= 2) {
            ignoreWarp = false;
            return;
        }
        if (Math.abs(dx) > 1 || Math.abs(dy) > 1) {
            mouseDX += dx;
            mouseDY += dy;
            ignoreWarp = true;
            robot.mouseMove(center.x, center.y);
        }
    }

    /**
     * Handles wheel movement.
     *
     * @param e event
     */
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        wheel += e.getWheelRotation();
    }

    private void centerMouse() {
        if (captured && canvas != null && robot != null && canvas.isShowing()) {
            Point center = centerPoint();
            robot.mouseMove(center.x, center.y);
        }
    }

    private void updateCursor() {
        if (canvas == null) {
            return;
        }
        if (captured) {
            Image image = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            canvas.setCursor(Toolkit.getDefaultToolkit().createCustomCursor(image, new Point(0, 0), "blank"));
        } else {
            canvas.setCursor(Cursor.getDefaultCursor());
        }
    }

    private Point centerPoint() {
        Point p = canvas.getLocationOnScreen();
        return new Point(p.x + canvas.getWidth() / 2, p.y + canvas.getHeight() / 2);
    }
}
