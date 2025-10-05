package cli;

import algorithms.HeapSort;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
public class HeapSortBenchmark {

    @Param({"100", "1000", "10000", "100000"})
    private int n;

    private int[] arr;

    @Setup(Level.Trial)
    public void setup() {
        arr = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt();
        }
    }

    @Benchmark
    public void benchmarkHeapSort() {
        new HeapSort().sort(arr.clone()); // Clone to avoid sorting already sorted
    }

    public static void main(String[] args) throws Exception {
        Options opt = new OptionsBuilder()
                .include(HeapSortBenchmark.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(opt).run();
    }
}