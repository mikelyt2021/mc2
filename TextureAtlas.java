import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Procedural block texture atlas.
 */
public class TextureAtlas {
    /** Cell size. */
    public static final int CELL = 16;
    /** Atlas image. */
    public final BufferedImage image = new BufferedImage(256, 256, BufferedImage.TYPE_INT_ARGB);

    /**
     * Creates and draws all block textures.
     */
    public TextureAtlas() {
        Graphics2D g = image.createGraphics();
        Random random = new Random(7);
        for (Block b : Block.values()) {
            int tx = (b.id % 16) * CELL;
            int ty = (b.id / 16) * CELL;
            g.setColor(b.color);
            g.fillRect(tx, ty, CELL, CELL);
            for (int i = 0; i < 45; i++) {
                int shade = random.nextInt(45) - 22;
                Color base = b.color;
                int r = (int) MathUtils.clamp(base.getRed() + shade, 0, 255);
                int gr = (int) MathUtils.clamp(base.getGreen() + shade, 0, 255);
                int bl = (int) MathUtils.clamp(base.getBlue() + shade, 0, 255);
                g.setColor(new Color(r, gr, bl, Math.max(30, base.getAlpha())));
                g.fillRect(tx + random.nextInt(CELL), ty + random.nextInt(CELL), 1 + random.nextInt(3), 1 + random.nextInt(3));
            }
            if (b.name.contains("Ore")) {
                g.setColor(Color.WHITE);
                for (int i = 0; i < 5; i++) g.fillRect(tx + random.nextInt(14), ty + random.nextInt(14), 2, 2);
            }
        }
        g.dispose();
    }

    /**
     * Gets the color of a block texture.
     *
     * @param block block
     * @param u u 0..1
     * @param v v 0..1
     * @return argb color
     */
    public int sample(Block block, double u, double v) {
        int tx = (block.id % 16) * CELL + (int) MathUtils.clamp(u * CELL, 0, CELL - 1);
        int ty = (block.id / 16) * CELL + (int) MathUtils.clamp(v * CELL, 0, CELL - 1);
        return image.getRGB(tx, ty);
    }
}
