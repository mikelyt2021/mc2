import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Small worker thread pool.
 */
public class ThreadPool {
    private final Queue<Runnable> tasks = new LinkedList<>();
    private final List<Thread> workers = new ArrayList<>();
    private boolean running = true;

    /**
     * Creates a pool.
     *
     * @param count worker count
     */
    public ThreadPool(int count) {
        for (int i = 0; i < count; i++) {
            Thread t = new Thread(this::run, "worker-" + i);
            t.setDaemon(true);
            t.start();
            workers.add(t);
        }
    }

    /**
     * Submits a task.
     *
     * @param task task
     */
    public void submit(Runnable task) {
        synchronized (tasks) {
            tasks.add(task);
            tasks.notifyAll();
        }
    }

    /**
     * Stops workers.
     */
    public void shutdown() {
        running = false;
        synchronized (tasks) {
            tasks.notifyAll();
        }
    }

    private void run() {
        while (running) {
            Runnable task;
            synchronized (tasks) {
                while (tasks.isEmpty() && running) {
                    try {
                        tasks.wait();
                    } catch (InterruptedException ignored) {
                    }
                }
                task = tasks.poll();
            }
            if (task != null) task.run();
        }
    }
}
