package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

public class ShellSortTest {
    @Test
    void testEmptyArray() {
        int[] arr = {};
        new ShellSort().sort(arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void testSingleElement() {
        int[] arr = {1};
        new ShellSort().sort(arr);
        assertArrayEquals(new int[]{1}, arr);
    }

    @Test
    void testDuplicates() {
        int[] arr = {3, 1, 3, 2, 1};
        int[] expected = {1, 1, 2, 3, 3};
        new ShellSort().sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testSorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = arr.clone();
        new ShellSort().sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        new ShellSort().sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testRandom() {
        int[] arr = new int[100];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt();
        }
        int[] expected = arr.clone();
        Arrays.sort(expected);
        new ShellSort().sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testNullInput() {
        ShellSort sorter = new ShellSort();
        sorter.sort(null);
        assertNull(sorter.getTracker());
    }

    @Test
    void testAgainstJavaSort() {
        int[] arr = new int[1000];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt();
        }
        int[] expected = arr.clone();
        Arrays.sort(expected);
        new ShellSort().sort(arr);
        assertArrayEquals(expected, arr);
    }
}