import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

/**
 * Save and load manager for level and chunk files.
 */
public class SaveManager {
    private final File folder;

    /**
     * Creates a save manager.
     *
     * @param folder folder
     */
    public SaveManager(File folder) {
        this.folder = folder;
        if (!folder.exists()) folder.mkdirs();
    }

    /**
     * Saves level data.
     *
     * @param seed seed
     * @param player player
     */
    public void saveLevel(long seed, Player player) {
        try (NBTWriter w = new NBTWriter(new FileOutputStream(new File(folder, "level.dat")))) {
            w.writeLong("seed", seed);
            w.writeDouble("px", player.x);
            w.writeDouble("py", player.y);
            w.writeDouble("pz", player.z);
            w.writeDouble("yaw", player.yaw);
            w.writeDouble("pitch", player.pitch);
            w.writeDouble("health", player.health);
            w.writeDouble("hunger", player.hunger);
            w.end();
        } catch (IOException ex) {
            System.err.println("Level save failed: " + ex.getMessage());
        }
    }

    /**
     * Loads level data into a player.
     *
     * @param player player
     * @return loaded seed or zero
     */
    public long loadLevel(Player player) {
        File file = new File(folder, "level.dat");
        if (!file.exists()) return 0L;
        try (NBTReader r = new NBTReader(new FileInputStream(file))) {
            player.x = r.getDouble("px", player.x);
            player.y = r.getDouble("py", player.y);
            player.z = r.getDouble("pz", player.z);
            player.yaw = r.getDouble("yaw", player.yaw);
            player.pitch = r.getDouble("pitch", player.pitch);
            player.health = r.getDouble("health", player.health);
            player.hunger = r.getDouble("hunger", player.hunger);
            return r.getLong("seed", 0L);
        } catch (IOException ex) {
            return 0L;
        }
    }

    /**
     * Saves a chunk.
     *
     * @param chunk chunk
     */
    public void saveChunk(Chunk chunk) {
        File region = new File(folder, "region");
        if (!region.exists()) region.mkdirs();
        File file = new File(region, "c." + chunk.cx + "." + chunk.cz + ".mcr");
        try {
            ByteArrayOutputStream raw = new ByteArrayOutputStream();
            try (NBTWriter w = new NBTWriter(raw)) {
                w.writeInt("cx", chunk.cx);
                w.writeInt("cz", chunk.cz);
                w.writeShorts("blocks", chunk.rawBlocks());
                w.writeBytes("light", chunk.rawLight());
                w.end();
            }
            try (DeflaterOutputStream out = new DeflaterOutputStream(new FileOutputStream(file))) {
                out.write(raw.toByteArray());
            }
        } catch (IOException ex) {
            System.err.println("Chunk save failed: " + ex.getMessage());
        }
    }

    /**
     * Loads a chunk.
     *
     * @param cx chunk x
     * @param cz chunk z
     * @return chunk or null
     */
    public Chunk loadChunk(int cx, int cz) {
        File file = new File(new File(folder, "region"), "c." + cx + "." + cz + ".mcr");
        if (!file.exists()) return null;
        try (InflaterInputStream in = new InflaterInputStream(new FileInputStream(file))) {
            ByteArrayOutputStream raw = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int read;
            while ((read = in.read(buf)) >= 0) raw.write(buf, 0, read);
            try (NBTReader r = new NBTReader(new ByteArrayInputStream(raw.toByteArray()))) {
                Chunk chunk = new Chunk(cx, cz);
                short[] blocks = r.getShorts("blocks");
                byte[] light = r.getBytes("light");
                System.arraycopy(blocks, 0, chunk.rawBlocks(), 0, Math.min(blocks.length, chunk.rawBlocks().length));
                System.arraycopy(light, 0, chunk.rawLight(), 0, Math.min(light.length, chunk.rawLight().length));
                chunk.generated = true;
                chunk.meshDirty = true;
                return chunk;
            }
        } catch (IOException ex) {
            return null;
        }
    }
}
