import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Simple NBT-like binary writer.
 */
public class NBTWriter implements AutoCloseable {
    private final DataOutputStream out;

    /**
     * Creates a writer.
     *
     * @param stream output stream
     */
    public NBTWriter(OutputStream stream) {
        out = new DataOutputStream(stream);
    }

    /**
     * Writes an int.
     *
     * @param name field name
     * @param value value
     * @throws IOException on write failure
     */
    public void writeInt(String name, int value) throws IOException {
        out.writeUTF(name);
        out.writeByte(1);
        out.writeInt(value);
    }

    /**
     * Writes a long.
     *
     * @param name field name
     * @param value value
     * @throws IOException on write failure
     */
    public void writeLong(String name, long value) throws IOException {
        out.writeUTF(name);
        out.writeByte(2);
        out.writeLong(value);
    }

    /**
     * Writes a double.
     *
     * @param name field name
     * @param value value
     * @throws IOException on write failure
     */
    public void writeDouble(String name, double value) throws IOException {
        out.writeUTF(name);
        out.writeByte(3);
        out.writeDouble(value);
    }

    /**
     * Writes bytes.
     *
     * @param name field name
     * @param data bytes
     * @throws IOException on write failure
     */
    public void writeBytes(String name, byte[] data) throws IOException {
        out.writeUTF(name);
        out.writeByte(4);
        out.writeInt(data.length);
        out.write(data);
    }

    /**
     * Writes shorts.
     *
     * @param name field name
     * @param data shorts
     * @throws IOException on write failure
     */
    public void writeShorts(String name, short[] data) throws IOException {
        out.writeUTF(name);
        out.writeByte(5);
        out.writeInt(data.length);
        for (short s : data) out.writeShort(s);
    }

    /**
     * Ends the compound.
     *
     * @throws IOException on write failure
     */
    public void end() throws IOException {
        out.writeUTF("");
        out.writeByte(0);
    }

    /**
     * Closes the writer.
     *
     * @throws IOException on close failure
     */
    @Override
    public void close() throws IOException {
        out.close();
    }
}
