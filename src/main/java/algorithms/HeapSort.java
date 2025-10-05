package algorithms;

import metrics.PerformanceTracker;

public class HeapSort {
    private PerformanceTracker tracker = new PerformanceTracker();

    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; // Handle edge cases
        }
        tracker.reset();
        int n = arr.length;

        // Bottom-up heapify (build max-heap in O(n))
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extract elements one by one
        for (int i = n - 1; i > 0; i--) {
            // Swap root with last element
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        tracker.incrementArrayAccesses(2); // Accessing left and right

        if (left < n) {
            tracker.incrementComparisons();
            tracker.incrementArrayAccesses(1); // Accessing arr[left]
            if (arr[left] > arr[largest]) {
                largest = left;
            }
        }

        if (right < n) {
            tracker.incrementComparisons();
            tracker.incrementArrayAccesses(1); // Accessing arr[right]
            if (arr[right] > arr[largest]) {
                largest = right;
            }
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest); // Recursive call
        }
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        tracker.incrementSwaps();
        tracker.incrementArrayAccesses(3); // Read i, read j, write i, write j (temp is memory but count as access)
    }

    public PerformanceTracker getTracker() {
        return tracker;
    }
}