import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Priority queue for chunk loading work.
 */
public class ChunkLoadQueue {
    private static class Entry {
        int cx, cz, priority;
    }

    private final PriorityQueue<Entry> queue = new PriorityQueue<>(Comparator.comparingInt(e -> e.priority));

    /**
     * Adds a chunk request.
     *
     * @param cx chunk x
     * @param cz chunk z
     * @param priority priority
     */
    public void add(int cx, int cz, int priority) {
        Entry e = new Entry();
        e.cx = cx;
        e.cz = cz;
        e.priority = priority;
        queue.add(e);
    }

    /**
     * Polls the next request.
     *
     * @return coordinates or null
     */
    public int[] poll() {
        Entry e = queue.poll();
        return e == null ? null : new int[]{e.cx, e.cz};
    }

    /**
     * Checks emptiness.
     *
     * @return true if empty
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
