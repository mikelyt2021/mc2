import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

/**
 * Procedural sound synthesizer.
 */
public class SoundManager {
    private double volume = 0.5;
    private long lastPlayed;

    /**
     * Sets volume.
     *
     * @param volume volume 0..1
     */
    public void setVolume(double volume) {
        this.volume = MathUtils.clamp(volume, 0, 1);
    }

    /**
     * Plays block place sound.
     */
    public void place() {
        tone(180, 38);
    }

    /**
     * Plays block break sound.
     */
    public void blockBreak() {
        noise(55);
    }

    /**
     * Plays jump sound.
     */
    public void jump() {
        tone(240, 30);
    }

    /**
     * Plays pickup sound.
     */
    public void pickup() {
        chirp(520, 760, 45);
    }

    /**
     * Plays creeper hiss.
     */
    public void creeper() {
        noise(220);
    }

    /**
     * Plays explosion.
     */
    public void explosion() {
        noise(280);
    }

    private void tone(double hz, int ms) {
        play(ms, (i, rate) -> {
            return Math.sin(i * hz * Math.PI * 2 / rate);
        });
    }

    private void chirp(double start, double end, int ms) {
        play(ms, (i, rate) -> {
            double t = i / (rate * ms / 1000.0);
            double hz = MathUtils.lerp(start, end, t);
            return Math.sin(i * hz * Math.PI * 2 / rate) * (1 - t);
        });
    }

    private void noise(int ms) {
        play(ms, (i, rate) -> (Math.random() * 2 - 1) * 0.45);
    }

    private synchronized void play(int ms, Sample sample) {
        long now = System.currentTimeMillis();
        if (now - lastPlayed < 18) {
            return;
        }
        lastPlayed = now;
        new Thread(() -> {
            try {
                float rate = 22050;
                AudioFormat fmt = new AudioFormat(rate, 8, 1, true, false);
                SourceDataLine line = AudioSystem.getSourceDataLine(fmt);
                line.open(fmt);
                line.start();
                int count = (int) (rate * ms / 1000.0);
                byte[] data = new byte[count];
                for (int i = 0; i < count; i++) {
                    double t = i / (double) Math.max(1, count - 1);
                    double envelope = Math.sin(Math.PI * t);
                    double s = MathUtils.clamp(sample.at(i, rate) * envelope, -1, 1);
                    data[i] = (byte) (s * 35 * volume);
                }
                line.write(data, 0, data.length);
                line.drain();
                line.close();
            } catch (Exception ignored) {
            }
        }, "sound").start();
    }

    private interface Sample {
        double at(int index, double rate);
    }
}
