package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class HeapSortTest {

    @Test
    void testEmptyArray() {
        int[] arr = {};
        new HeapSort().sort(arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void testSingleElement() {
        int[] arr = {5};
        new HeapSort().sort(arr);
        assertArrayEquals(new int[]{5}, arr);
    }

    @Test
    void testDuplicates() {
        int[] arr = {3, 1, 3, 2};
        new HeapSort().sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 3}, arr);
    }

    @Test
    void testSorted() {
        int[] arr = {1, 2, 3, 4};
        new HeapSort().sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr);
    }

    @Test
    void testReverseSorted() {
        int[] arr = {4, 3, 2, 1};
        new HeapSort().sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr);
    }

    @Test
    void testRandom() {
        int[] arr = {3, 7, 1, 4, 2};
        int[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);
        new HeapSort().sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testNullInput() {
        int[] arr = null;
        new HeapSort().sort(arr); // Should handle gracefully, no exception
    }
    @Test
    void testRandomLarge() {
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            int[] arr = new int[100];
            for (int j = 0; j < 100; j++) {
                arr[j] = rand.nextInt();
            }
            int[] expected = arr.clone();
            Arrays.sort(expected);
            new HeapSort().sort(arr);
            assertArrayEquals(expected, arr);
        }
    }
}