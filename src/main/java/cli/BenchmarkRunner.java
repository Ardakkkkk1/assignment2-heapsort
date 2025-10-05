package cli;

import algorithms.HeapSort;
import algorithms.ShellSort;
import metrics.PerformanceTracker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java cli.BenchmarkRunner <algorithm> <input_size> [random|sorted|reverse|nearly]");
            System.out.println("algorithm: heap or shell");
            return;
        }

        try {
            String algorithm = args[0];
            int n = Integer.parseInt(args[1]);
            String type = args.length > 2 ? args[2] : "random";

            if (!algorithm.equals("heap") && !algorithm.equals("shell")) {
                System.out.println("Invalid algorithm: " + algorithm + ". Use heap or shell.");
                return;
            }
            if (!type.equals("random") && !type.equals("sorted") && !type.equals("reverse") && !type.equals("nearly")) {
                System.out.println("Invalid type: " + type + ". Use random, sorted, reverse, or nearly.");
                return;
            }

            System.out.println("Running " + algorithm + " with n=" + n + ", type=" + type);

            int[] arr = generateArray(n, type);

            PerformanceTracker tracker;
            long startTime = System.nanoTime();
            if (algorithm.equals("heap")) {
                HeapSort sorter = new HeapSort();
                sorter.sort(arr);
                tracker = sorter.getTracker();
            } else {
                ShellSort sorter = new ShellSort();
                sorter.sort(arr);
                tracker = sorter.getTracker();
            }
            long endTime = System.nanoTime();

            System.out.println("Sorted array (first 10 elements): " + Arrays.toString(Arrays.copyOf(arr, Math.min(10, arr.length))));
            System.out.println("Time (ns): " + (endTime - startTime));
            System.out.println("Comparisons: " + tracker.getComparisons());
            System.out.println("Swaps: " + tracker.getSwaps());
            System.out.println("Array Accesses: " + tracker.getArrayAccesses());

            File dir = new File("docs/performance-plots");
            System.out.println("Checking directory: " + dir.getAbsolutePath());
            if (!dir.exists()) {
                System.out.println("Creating directory: " + dir.getAbsolutePath());
                if (dir.mkdirs()) {
                    System.out.println("Directory created successfully");
                } else {
                    System.out.println("Failed to create directory");
                }
            } else {
                System.out.println("Directory already exists");
            }

            String csvFile = "docs/performance-plots/benchmark_" + algorithm + "_" + n + "_" + type + ".csv";
            System.out.println("Attempting to write to: " + new File(csvFile).getAbsolutePath());
            try (FileWriter writer = new FileWriter(csvFile)) {
                writer.write("n,time_ns,comparisons,swaps,array_accesses\n");
                writer.write(n + "," + (endTime - startTime) + "," + tracker.getComparisons() + "," + tracker.getSwaps() + "," + tracker.getArrayAccesses() + "\n");
                System.out.println("CSV written successfully: " + csvFile);
            } catch (IOException e) {
                System.err.println("Error writing CSV to " + csvFile + ": " + e.getMessage());
                e.printStackTrace();
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid input size: " + args[1]);
        }
    }

    private static int[] generateArray(int n, String type) {
        int[] arr = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(1000000);
        }
        if ("sorted".equals(type)) {
            Arrays.sort(arr);
        } else if ("reverse".equals(type)) {
            Arrays.sort(arr);
            reverse(arr);
        } else if ("nearly".equals(type)) {
            Arrays.sort(arr);
            for (int i = 0; i < Math.min(10, n); i++) {
                int idx1 = rand.nextInt(n);
                int idx2 = rand.nextInt(n);
                int temp = arr[idx1];
                arr[idx1] = arr[idx2];
                arr[idx2] = temp;
            }
        }
        return arr;
    }

    private static void reverse(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }
}