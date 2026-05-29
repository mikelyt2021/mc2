import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple NBT-like binary reader.
 */
public class NBTReader implements AutoCloseable {
    private final DataInputStream in;
    private final Map<String, Object> values = new HashMap<>();

    /**
     * Creates and reads a compound.
     *
     * @param stream input stream
     * @throws IOException on read failure
     */
    public NBTReader(InputStream stream) throws IOException {
        in = new DataInputStream(stream);
        readAll();
    }

    /**
     * Gets an int.
     *
     * @param name field
     * @param fallback fallback
     * @return value
     */
    public int getInt(String name, int fallback) {
        Object v = values.get(name);
        return v instanceof Integer ? (Integer) v : fallback;
    }

    /**
     * Gets a long.
     *
     * @param name field
     * @param fallback fallback
     * @return value
     */
    public long getLong(String name, long fallback) {
        Object v = values.get(name);
        return v instanceof Long ? (Long) v : fallback;
    }

    /**
     * Gets a double.
     *
     * @param name field
     * @param fallback fallback
     * @return value
     */
    public double getDouble(String name, double fallback) {
        Object v = values.get(name);
        return v instanceof Double ? (Double) v : fallback;
    }

    /**
     * Gets bytes.
     *
     * @param name field
     * @return bytes
     */
    public byte[] getBytes(String name) {
        Object v = values.get(name);
        return v instanceof byte[] ? (byte[]) v : new byte[0];
    }

    /**
     * Gets shorts.
     *
     * @param name field
     * @return shorts
     */
    public short[] getShorts(String name) {
        Object v = values.get(name);
        return v instanceof short[] ? (short[]) v : new short[0];
    }

    /**
     * Closes the reader.
     *
     * @throws IOException on close failure
     */
    @Override
    public void close() throws IOException {
        in.close();
    }

    private void readAll() throws IOException {
        try {
            while (true) {
                String name = in.readUTF();
                int type = in.readByte();
                if (type == 0) break;
                if (type == 1) values.put(name, in.readInt());
                else if (type == 2) values.put(name, in.readLong());
                else if (type == 3) values.put(name, in.readDouble());
                else if (type == 4) {
                    byte[] data = new byte[in.readInt()];
                    in.readFully(data);
                    values.put(name, data);
                } else if (type == 5) {
                    short[] data = new short[in.readInt()];
                    for (int i = 0; i < data.length; i++) data[i] = in.readShort();
                    values.put(name, data);
                }
            }
        } catch (EOFException ignored) {
        }
    }
}
