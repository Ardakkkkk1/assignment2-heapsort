package cli;

import algorithms.HeapSort;
import metrics.PerformanceTracker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java cli.BenchmarkRunner <input_size> [random|sorted|reverse|nearly]");
            return;
        }

        try {
            int n = Integer.parseInt(args[0]);
            String type = args.length > 1 ? args[1] : "random";

            // Проверка валидности аргументов
            if (!type.equals("random") && !type.equals("sorted") && !type.equals("reverse") && !type.equals("nearly")) {
                System.out.println("Invalid type: " + type + ". Use random, sorted, reverse, or nearly.");
                return;
            }

            System.out.println("Running with n=" + n + ", type=" + type);

            int[] arr = generateArray(n, type);

            HeapSort sorter = new HeapSort();
            long startTime = System.nanoTime();
            sorter.sort(arr);
            long endTime = System.nanoTime();

            PerformanceTracker tracker = sorter.getTracker();

            // Вывод для отладки
            System.out.println("Sorted array (first 10 elements): " + Arrays.toString(Arrays.copyOf(arr, Math.min(10, arr.length))));
            System.out.println("Time (ns): " + (endTime - startTime));
            System.out.println("Comparisons: " + tracker.getComparisons());
            System.out.println("Swaps: " + tracker.getSwaps());
            System.out.println("Array Accesses: " + tracker.getArrayAccesses());

            // Создание директории и запись CSV
            File dir = new File("docs/performance-plots");
            if (!dir.exists()) {
                System.out.println("Creating directory: " + dir.getPath());
                dir.mkdirs();
            }

            String csvFile = "docs/performance-plots/benchmark_" + n + "_" + type + ".csv";
            System.out.println("Writing to: " + csvFile);
            try (FileWriter writer = new FileWriter(csvFile)) {
                writer.write("n,time_ns,comparisons,swaps,array_accesses\n");
                writer.write(n + "," + (endTime - startTime) + "," + tracker.getComparisons() + "," + tracker.getSwaps() + "," + tracker.getArrayAccesses() + "\n");
                System.out.println("CSV written successfully");
            } catch (IOException e) {
                System.err.println("Error writing CSV: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid input size: " + args[0]);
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