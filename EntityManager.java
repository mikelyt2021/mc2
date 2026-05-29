import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Tracks and updates active entities.
 */
public class EntityManager {
    private final List<Entity> entities = new ArrayList<>();
    private final Random random = new Random();

    /**
     * Adds an entity.
     *
     * @param entity entity
     */
    public void add(Entity entity) {
        entities.add(entity);
    }

    /**
     * Updates all entities and spawns mobs.
     *
     * @param game game
     */
    public void tick(Game game) {
        if (game.ticks % 200 == 0 && entities.size() < 24) {
            double x = game.player.x + random.nextInt(40) - 20;
            double z = game.player.z + random.nextInt(40) - 20;
            int y = game.world.surfaceHeight((int) x, (int) z) + 1;
            if (random.nextBoolean()) add(new CowEntity(x, y, z)); else add(new ZombieEntity(x, y, z));
        }
        Iterator<Entity> it = entities.iterator();
        while (it.hasNext()) {
            Entity e = it.next();
            e.update(game);
            if (!e.alive) it.remove();
        }
    }

    /**
     * Renders entities as projected billboards.
     *
     * @param g graphics
     * @param camera camera
     * @param w width
     * @param h height
     */
    public void render(Graphics2D g, Camera camera, int w, int h) {
        for (Entity e : entities) {
            double[] p = project(camera, e.x, e.y + e.height / 2, e.z, w, h);
            if (p[2] <= 0) continue;
            int sh = (int) (90 / p[2] * e.height);
            int sw = Math.max(3, sh / 2);
            g.setColor(color(e));
            g.fillRect((int) p[0] - sw / 2, (int) p[1] - sh / 2, sw, sh);
            g.setColor(Color.BLACK);
            g.drawRect((int) p[0] - sw / 2, (int) p[1] - sh / 2, sw, sh);
        }
    }

    private static Color color(Entity e) {
        if (e instanceof ZombieEntity) return new Color(55, 150, 65);
        if (e instanceof CreperEntity) return new Color(70, 220, 70);
        if (e instanceof SheepEntity) return Color.WHITE;
        if (e instanceof CowEntity) return new Color(120, 80, 55);
        if (e instanceof DropEntity) return Color.YELLOW;
        return Color.MAGENTA;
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
