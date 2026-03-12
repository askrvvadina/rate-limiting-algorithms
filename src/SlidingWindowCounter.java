public class SlidingWindowCounter {
    private final int limit;
    private final long windowSize;
    private int currentWindowCount;
    private int previousWindowCount;
    private long windowStart;

    public SlidingWindowCounter(int limit, long windowSize) {
        this.limit = limit;
        this.windowSize = windowSize;
        this.windowStart = System.currentTimeMillis();
    }

    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        long timePassed = now - windowStart;
        if (timePassed >= windowSize) {
            previousWindowCount = currentWindowCount;
            currentWindowCount = 0;
            windowStart = now;
            timePassed = 0;
        }
        double weight = (double) (windowSize - timePassed) / windowSize;
        double estimatedCount = previousWindowCount * weight + currentWindowCount;
        if (estimatedCount >= limit) {
            return false;
        }
        currentWindowCount++;
        return true;
    }
}