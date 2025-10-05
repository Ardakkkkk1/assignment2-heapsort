package algorithms;

import metrics.PerformanceTracker;

/**
 * Sorts an array using in-place Shell Sort with Sedgewick gap sequence.
 * Tracks comparisons, swaps, and array accesses via PerformanceTracker.
 */
public class ShellSort {
    private PerformanceTracker tracker;

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        tracker = new PerformanceTracker(); // Инициализируем только при валидном входе
        tracker.reset();
        int n = arr.length;

        // Sedgewick gap sequence
        int[] gaps = {701, 301, 109, 41, 19, 5, 1};

        // Sort with gaps
        for (int gap : gaps) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                tracker.incrementArrayAccesses(1);
                int j;
                for (j = i; j >= gap; j -= gap) {
                    tracker.incrementComparisons();
                    tracker.incrementArrayAccesses(1);
                    if (arr[j - gap] <= temp) {
                        break;
                    }
                    arr[j] = arr[j - gap];
                    tracker.incrementArrayAccesses(2);
                    tracker.incrementSwaps();
                }
                arr[j] = temp;
                tracker.incrementArrayAccesses(1);
            }
        }
    }

    public PerformanceTracker getTracker() {
        return tracker;
    }
}