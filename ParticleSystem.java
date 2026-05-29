import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Block, smoke, splash, and explosion particles.
 */
public class ParticleSystem {
    private static class Particle {
        double x, y, z, vx, vy, vz;
        int life;
        Color color;
    }

    private final List<Particle> particles = new ArrayList<>();
    private final Random random = new Random();

    /**
     * Spawns block break particles.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param block block
     */
    public void blockBreak(int x, int y, int z, Block block) {
        for (int i = 0; i < 9; i++) add(x + 0.5, y + 0.5, z + 0.5, block.color, 20);
    }

    /**
     * Spawns explosion particles.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public void explosion(double x, double y, double z) {
        for (int i = 0; i < 80; i++) add(x, y, z, i % 2 == 0 ? Color.GRAY : new Color(90, 180, 90), 40);
    }

    /**
     * Updates particles.
     */
    public void tick() {
        Iterator<Particle> it = particles.iterator();
        while (it.hasNext()) {
            Particle p = it.next();
            p.x += p.vx;
            p.y += p.vy;
            p.z += p.vz;
            p.vy -= 0.035;
            if (--p.life <= 0) it.remove();
        }
    }

    /**
     * Renders particles.
     *
     * @param g graphics
     * @param camera camera
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, Camera camera, int w, int h) {
        for (Particle p : particles) {
            double[] pr = project(camera, p.x, p.y, p.z, w, h);
            if (pr[2] > 0) {
                g.setColor(p.color);
                int s = Math.max(1, (int) (35 / pr[2]));
                g.fillRect((int) pr[0], (int) pr[1], s, s);
            }
        }
    }

    private void add(double x, double y, double z, Color color, int life) {
        Particle p = new Particle();
        p.x = x;
        p.y = y;
        p.z = z;
        p.vx = (random.nextDouble() - 0.5) * 0.18;
        p.vy = random.nextDouble() * 0.18;
        p.vz = (random.nextDouble() - 0.5) * 0.18;
        p.life = life;
        p.color = color;
        particles.add(p);
    }

    private static double[] project(Camera c, double x, double y, double z, int w, int h) {
        double dx = x - c.x, dy = y - c.y, dz = z - c.z;
        double sy = Math.sin(-c.yaw), cy = Math.cos(-c.yaw);
        double xz = dx * cy - dz * sy, zz = dx * sy + dz * cy;
        double sp = Math.sin(-c.pitch), cp = Math.cos(-c.pitch);
        double yy = dy * cp - zz * sp, z2 = dy * sp + zz * cp;
        if (z2 <= 0.05) return new double[]{0, 0, -1};
        double scale = (w * 0.5) / Math.tan(Math.toRadians(c.fov) / 2.0);
        return new double[]{w / 2.0 + xz / z2 * scale, h / 2.0 - yy / z2 * scale, z2};
    }
}
