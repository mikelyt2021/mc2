import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Stroke;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Java2D software 3D renderer.
 */
public class Renderer {
    private static final int MAX_DRAW_FACES = 16000;
    private final SkyRenderer sky = new SkyRenderer();
    private final BlockRenderer blocks = new BlockRenderer();
    private final FogRenderer fog = new FogRenderer();
    private final TextureAtlas atlas = new TextureAtlas();
    private final Map<Long, ChunkMesh> meshes = new HashMap<>();
    private final List<ChunkMesh.Face> faceBuffer = new ArrayList<>(8192);
    private final int[] xs = new int[4];
    private final int[] ys = new int[4];

    /**
     * Renders a frame.
     *
     * @param game game
     */
    public void render(Game game) {
        BufferStrategy bs = game.window.canvas.getBufferStrategy();
        if (bs == null) {
            return;
        }
        Graphics2D g = (Graphics2D) bs.getDrawGraphics();
        int w = game.window.canvas.getWidth();
        int h = game.window.canvas.getHeight();
        sky.render(g, w, h, game.ticks);
        List<ChunkMesh.Face> faces = visibleFaces(game, w, h);
        faces.sort(Comparator.comparingDouble(f -> -f.sortDistance));
        RenderState state = new RenderState(game.camera, w, h, game.options.renderDistance * 16.0);
        int start = Math.max(0, faces.size() - MAX_DRAW_FACES);
        for (int i = start; i < faces.size(); i++) {
            ChunkMesh.Face face = faces.get(i);
            drawFace(g, state, face);
        }
        drawSelectionOutline(g, game, state);
        game.entities.render(g, game.camera, w, h);
        game.particles.render(g, game.camera, w, h);
        game.hud.render(g, game, w, h);
        if (game.screen == Game.Screen.INVENTORY) game.inventoryScreen.render(g, game, w, h);
        if (game.screen == Game.Screen.CRAFTING) game.craftingScreen.render(g, game, w, h);
        if (game.screen == Game.Screen.PAUSE) game.pauseScreen.render(g, w, h);
        if (game.screen == Game.Screen.OPTIONS) game.options.render(g, w, h);
        g.dispose();
        bs.show();
    }

    /**
     * Returns the atlas.
     *
     * @return texture atlas
     */
    public TextureAtlas atlas() {
        return atlas;
    }

    private List<ChunkMesh.Face> visibleFaces(Game game, int w, int h) {
        faceBuffer.clear();
        int pcx = MathUtils.floor(game.player.x) >> 4;
        int pcz = MathUtils.floor(game.player.z) >> 4;
        int rd = game.options.renderDistance;
        RenderState state = new RenderState(game.camera, w, h, rd * 16.0);
        for (int cx = pcx - rd; cx <= pcx + rd; cx++) {
            for (int cz = pcz - rd; cz <= pcz + rd; cz++) {
                if ((cx - pcx) * (cx - pcx) + (cz - pcz) * (cz - pcz) > rd * rd) continue;
                if (!chunkInView(state, cx, cz)) continue;
                Chunk c = game.world.getChunk(cx, cz);
                long key = (((long) cx) << 32) ^ (cz & 0xffffffffL);
                ChunkMesh mesh = meshes.get(key);
                if (mesh == null) {
                    mesh = new ChunkMesh();
                    meshes.put(key, mesh);
                }
                if (c.meshDirty) mesh.rebuild(game.world, c);
                addFaces(game.camera, mesh.opaque);
                addFaces(game.camera, mesh.transparent);
            }
        }
        return faceBuffer;
    }

    private void addFaces(Camera camera, List<ChunkMesh.Face> faces) {
        for (ChunkMesh.Face face : faces) {
            if (!frontFacing(camera, face)) continue;
            if (camera.y > WorldGenerator.SEA_LEVEL && face.y < camera.y - 24) continue;
            face.sortDistance = dist2(camera, face.x + 0.5, face.y + 0.5, face.z + 0.5);
            faceBuffer.add(face);
        }
    }

    private static boolean frontFacing(Camera camera, ChunkMesh.Face face) {
        switch (face.dir) {
            case 0: return camera.x > face.x + 1;
            case 1: return camera.x < face.x;
            case 2: return camera.y > face.y + 1;
            case 3: return camera.y < face.y;
            case 4: return camera.z > face.z + 1;
            default: return camera.z < face.z;
        }
    }

    private void drawFace(Graphics2D g, RenderState s, ChunkMesh.Face f) {
        double avg = 0;
        for (int i = 0; i < 4; i++) {
            double x = cornerX(f, i);
            double y = cornerY(f, i);
            double z = cornerZ(f, i);
            double dx = x - s.cam.x;
            double dy = y - s.cam.y;
            double dz = z - s.cam.z;
            double xz = dx * s.cosYaw - dz * s.sinYaw;
            double zz = dx * s.sinYaw + dz * s.cosYaw;
            double yy = dy * s.cosPitch - zz * s.sinPitch;
            double z2 = dy * s.sinPitch + zz * s.cosPitch;
            if (z2 <= 0.05 || z2 > s.far) return;
            xs[i] = (int) (s.halfW + xz / z2 * s.scale);
            ys[i] = (int) (s.halfH - yy / z2 * s.scale);
            avg += z2;
        }
        avg /= 4.0;
        if ((xs[0] < 0 && xs[1] < 0 && xs[2] < 0 && xs[3] < 0) || (xs[0] > s.w && xs[1] > s.w && xs[2] > s.w && xs[3] > s.w)) return;
        double shade = f.dir == 2 ? 1.0 : f.dir == 3 ? 0.58 : 0.78;
        int fogged = fog.fog(f.block.color.getRGB(), avg, s.far);
        Color old = f.block.color;
        blocks.face(g, xs, ys, new Color(fogged, true), shade * (1.0 - Math.min(0.35, avg / s.far * 0.35)));
        if (old.getAlpha() < 255) {
            g.setColor(new Color(fogged, true));
            g.drawPolygon(xs, ys, 4);
        }
    }

    private static double dist2(Camera c, double x, double y, double z) {
        double dx = c.x - x;
        double dy = c.y - y;
        double dz = c.z - z;
        return dx * dx + dy * dy + dz * dz;
    }

    private void drawSelectionOutline(Graphics2D g, Game game, RenderState s) {
        if (game.screen != Game.Screen.GAME) {
            return;
        }
        MathUtils.Vec3 origin = new MathUtils.Vec3(s.cam.x, s.cam.y, s.cam.z);
        RaycastResult hit = game.raycast.cast(game.world, origin, s.cam.forward(), 6.0);
        if (!hit.hit) {
            return;
        }

        double minX = hit.x - 0.002;
        double minY = hit.y - 0.002;
        double minZ = hit.z - 0.002;
        double maxX = hit.x + 1.002;
        double maxY = hit.y + 1.002;
        double maxZ = hit.z + 1.002;
        double[][] corners = {
            {minX, minY, minZ}, {maxX, minY, minZ}, {maxX, maxY, minZ}, {minX, maxY, minZ},
            {minX, minY, maxZ}, {maxX, minY, maxZ}, {maxX, maxY, maxZ}, {minX, maxY, maxZ}
        };
        int[][] screen = new int[8][2];
        for (int i = 0; i < corners.length; i++) {
            if (!project(s, corners[i][0], corners[i][1], corners[i][2], screen[i])) {
                return;
            }
        }

        int[][] edges = {
            {0, 1}, {1, 2}, {2, 3}, {3, 0},
            {4, 5}, {5, 6}, {6, 7}, {7, 4},
            {0, 4}, {1, 5}, {2, 6}, {3, 7}
        };
        Stroke oldStroke = g.getStroke();
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2.0f));
        for (int[] edge : edges) {
            int[] a = screen[edge[0]];
            int[] b = screen[edge[1]];
            g.drawLine(a[0], a[1], b[0], b[1]);
        }
        g.setStroke(oldStroke);
    }

    private static boolean project(RenderState s, double x, double y, double z, int[] out) {
        double dx = x - s.cam.x;
        double dy = y - s.cam.y;
        double dz = z - s.cam.z;
        double xz = dx * s.cosYaw - dz * s.sinYaw;
        double zz = dx * s.sinYaw + dz * s.cosYaw;
        double yy = dy * s.cosPitch - zz * s.sinPitch;
        double z2 = dy * s.sinPitch + zz * s.cosPitch;
        if (z2 <= 0.05 || z2 > s.far) {
            return false;
        }
        out[0] = (int) (s.halfW + xz / z2 * s.scale);
        out[1] = (int) (s.halfH - yy / z2 * s.scale);
        return true;
    }

    private static boolean chunkInView(RenderState s, int cx, int cz) {
        double centerX = cx * 16 + 8;
        double centerY = Chunk.HEIGHT * 0.5;
        double centerZ = cz * 16 + 8;
        double dx = centerX - s.cam.x;
        double dy = centerY - s.cam.y;
        double dz = centerZ - s.cam.z;
        double xz = dx * s.cosYaw - dz * s.sinYaw;
        double zz = dx * s.sinYaw + dz * s.cosYaw;
        double yy = dy * s.cosPitch - zz * s.sinPitch;
        double z2 = dy * s.sinPitch + zz * s.cosPitch;
        double radius = 182.0;
        if (z2 < -radius || z2 - radius > s.far) return false;
        double horizontalLimit = Math.max(1.0, z2) * s.tanHalfFov + radius;
        double verticalLimit = horizontalLimit * s.h / s.w + radius;
        return Math.abs(xz) <= horizontalLimit && Math.abs(yy) <= verticalLimit;
    }

    private static double cornerX(ChunkMesh.Face f, int i) {
        double x = f.x;
        switch (f.dir) {
            case 0: return x + 1;
            case 1: return x;
            case 2: return i == 1 || i == 2 ? x + 1 : x;
            case 3: return i == 1 || i == 2 ? x + 1 : x;
            case 4: return i < 2 ? x + 1 : x;
            default: return i >= 2 ? x + 1 : x;
        }
    }

    private static double cornerY(ChunkMesh.Face f, int i) {
        double y = f.y;
        switch (f.dir) {
            case 0:
            case 1:
            case 4:
            case 5:
                return i == 1 || i == 2 ? y + 1 : y;
            case 2:
                return y + 1;
            default:
                return y;
        }
    }

    private static double cornerZ(ChunkMesh.Face f, int i) {
        double z = f.z;
        switch (f.dir) {
            case 0: return i >= 2 ? z + 1 : z;
            case 1: return i < 2 ? z + 1 : z;
            case 2: return i < 2 ? z + 1 : z;
            case 3: return i >= 2 ? z + 1 : z;
            case 4: return z + 1;
            default: return z;
        }
    }

    private static class RenderState {
        final Camera cam;
        final int w;
        final int h;
        final double halfW;
        final double halfH;
        final double far;
        final double sinYaw;
        final double cosYaw;
        final double sinPitch;
        final double cosPitch;
        final double tanHalfFov;
        final double scale;

        RenderState(Camera cam, int w, int h, double far) {
            this.cam = cam;
            this.w = w;
            this.h = h;
            this.halfW = w * 0.5;
            this.halfH = h * 0.5;
            this.far = far;
            this.sinYaw = Math.sin(-cam.yaw);
            this.cosYaw = Math.cos(-cam.yaw);
            this.sinPitch = Math.sin(-cam.pitch);
            this.cosPitch = Math.cos(-cam.pitch);
            this.tanHalfFov = Math.tan(Math.toRadians(cam.fov) / 2.0);
            this.scale = halfW / tanHalfFov;
        }
    }
}
