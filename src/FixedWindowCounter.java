public class FixedWindowCounter {
    private final int limit;
    private final long windowSize;
    private int counter;
    private long windowStart;

    public FixedWindowCounter(int limit, long windowSize) {
        this.limit = limit;
        this.windowSize = windowSize;
        this.counter = 0;
        this.windowStart = System.currentTimeMillis();
    }

    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        if (now - windowStart >= windowSize) {
            counter = 0;
            windowStart = now;
        }
        if (counter < limit) {
            counter++;
            return true;
        }
        return false;
    }
}