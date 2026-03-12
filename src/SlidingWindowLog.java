import java.util.LinkedList;
import java.util.Queue;
public class SlidingWindowLog {
    private final int limit;
    private final long windowSize;
    private final Queue<Long> logs;

    public SlidingWindowLog(int limit, long windowSize) {
        this.limit = limit;
        this.windowSize = windowSize;
        this.logs = new LinkedList<>();
    }

    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        while (!logs.isEmpty() && now - logs.peek() >= windowSize) {
            logs.poll();
        }
        if (logs.size() < limit) {
            logs.add(now);
            return true;
        }
        return false;
    }
}