package algorithms;

/**
 * عدّاد المقارنات + الزمن — يُستخدم في القائمة 13.
 * المالك: Mostafa (M3) — المهمة M3.6.
 */
public class PerformanceTracker {
    private long comparisons;
    private long startNs;
    private long elapsedNs;

    public void countComparison() {
        comparisons++;
    }

    public void start() {
        startNs = System.nanoTime();
    }

    public void stop() {
        elapsedNs = System.nanoTime() - startNs;
    }

    public long getComparisons() {
        return comparisons;
    }

    public double getElapsedMs() {
        return elapsedNs / 1_000_000.0;
    }

    public void reset() {
        comparisons = 0;
        elapsedNs = 0;
    }
}
