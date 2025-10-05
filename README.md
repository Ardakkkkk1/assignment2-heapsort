# Assignment 2: Heap Sort and Shell Sort

## Overview
This project implements **Heap Sort** and **Shell Sort** algorithms in Java, with performance benchmarking and analysis. Both algorithms are tested for correctness and evaluated for performance across various input sizes (n=100, 1000, 10000, 100000) and data types (random, sorted, reverse, nearly-sorted). Metrics (time, comparisons, swaps, array accesses) are tracked using `PerformanceTracker` and stored as CSV files. Results are visualized in `sort_times.png` and analyzed in `analysis-report.md`.

## Project Structure
```
assignment2-heapsort/
├── pom.xml
├── docs/
│   ├── analysis-report.md
│   ├── analysis-report.pdf
│   ├── cross-review.md
│   └── performance-plots/
│       ├── benchmark_heap_*.csv (16 files)
│       ├── benchmark_shell_*.csv (16 files)
│       └── sort_times.png
├── src/
│   ├── main/java/algorithms/HeapSort.java
│   ├── main/java/algorithms/ShellSort.java
│   ├── main/java/metrics/PerformanceTracker.java
│   ├── main/java/cli/BenchmarkRunner.java
│   └── test/java/algorithms/HeapSortTest.java
│   └── test/java/algorithms/ShellSortTest.java
├── README.md
└── .gitignore
```

## Algorithms
- **Heap Sort**:
  - In-place, uses max-heap.
  - Time: Θ(n log n) for all cases.
  - Space: O(1).
- **Shell Sort**:
  - In-place, uses Sedgewick gap sequence.
  - Time: Θ(n^{4/3}) average, Ω(n log n) best-case.
  - Space: O(1).

## Setup
1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/assignment2-heapsort.git
   cd assignment2-heapsort
   ```
2. **Install dependencies**:
   - Ensure Maven and Java (JDK 8+) are installed.
   
     

## Usage
1. **Compile the project**:
   ```bash
   mvn clean compile
   ```
2. **Run tests**:
   ```bash
   mvn test
   ```
   - 16 tests (8 for Heap Sort, 8 for Shell Sort) verify correctness.
3. **Run benchmarks**:
   - For Heap Sort:
     ```bash
     java -cp target/classes cli.BenchmarkRunner heap <size> <type>
     ```
     Example: `java -cp target/classes cli.BenchmarkRunner heap 100 random`
   - For Shell Sort:
     ```bash
     java -cp target/classes cli.BenchmarkRunner shell <size> <type>
     ```
     Example: `java -cp target/classes cli.BenchmarkRunner shell 1000 nearly`
   - Sizes: 100, 1000, 10000, 100000
   - Types: random, sorted, reverse, nearly
   - Outputs CSV files in `docs/performance-plots/`.

   ```
   

## Results
- **Benchmarks**: 32 CSV files in `docs/performance-plots/` (16 for Heap Sort, 16 for Shell Sort).
- **Plot**: `sort_times.png` shows time (ms) vs input size for both algorithms across all input types.
- **Key Findings**:
  - Heap Sort: Stable Θ(n log n) performance (~19-27 ms for n=100000).
  - Shell Sort: Faster on nearly-sorted data (~20.889 ms for n=100000), slower on random/reverse (~46.379 ms for reverse).
  - See `docs/analysis-report.md` for detailed metrics and analysis.



## Future Work
- Benchmark alternative gap sequences for Shell Sort (e.g., Knuth).
- Add early termination to Shell Sort.
- Inline `PerformanceTracker` for better performance.
- Add Javadoc for private methods.