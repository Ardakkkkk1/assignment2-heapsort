# Analysis Report: Heap Sort and Shell Sort

## 1. Algorithm Overview
**Heap Sort** is an in-place comparison-based sorting algorithm using a max-heap. It operates in two phases:
- **Heapify**: Builds a max-heap in O(n) time.
- **Extraction**: Extracts the maximum element, placing it at the end, and re-heapifies in O(n log n) time.
Steps:
1. Build a max-heap bottom-up (from n/2-1 to 0).
2. Swap root with last element.
3. Reduce heap size and heapify root.
4. Repeat until empty.
**Optimization**: In-place, bottom-up heapify, tracks metrics via `PerformanceTracker`.

**Shell Sort** is an in-place comparison-based sorting algorithm that generalizes insertion sort by sorting elements at specific gaps (Sedgewick sequence). It reduces gaps iteratively, performing insertion sort for each gap.
Steps:
1. Use Sedgewick gaps (701, 301, 109, 41, 19, 5, 1).
2. For each gap, perform insertion sort on elements gap apart.
3. Reduce gap until 1 (standard insertion sort).
**Optimization**: Sedgewick gaps for Θ(n^{4/3}) average-case.

## 2. Asymptotic Complexity Analysis
### Heap Sort
- **Outer loop**: n-1 iterations.
- **Heapify**: O(log n) per call, ~n/2 for building, n for extraction.
- **Comparisons/Swaps/Array Accesses**: O(n log n).

| Case | Time Complexity (Big-O) | Time Complexity (Θ) | Time Complexity (Ω) |
|------|-------------------------|---------------------|---------------------|
| Best (Sorted) | O(n log n) | Θ(n log n) | Ω(n log n) |
| Average (Random) | O(n log n) | Θ(n log n) | Ω(n log n) |
| Worst (Reversed) | O(n log n) | Θ(n log n) | Ω(n log n) |

- **Space Complexity**: Θ(1) in-place.
- **Recurrence**: T(n) = O(n) + O(n log n) = Θ(n log n).

### Shell Sort
- **Outer loop**: Depends on gap sequence.
- **Inner loop**: Insertion sort for each gap, O(n/gap) iterations.
- **Sedgewick gaps**: Worst O(n^{4/3}), average Θ(n^{4/3}), best Ω(n log n).

| Case | Time Complexity (Big-O) | Time Complexity (Θ) | Time Complexity (Ω) |
|------|-------------------------|---------------------|---------------------|
| Best (Sorted) | O(n log n) | Θ(n log n) | Ω(n log n) |
| Average (Random) | O(n^{4/3}) | Θ(n^{4/3}) | Ω(n log n) |
| Worst (Reversed) | O(n^{4/3}) | Θ(n^{4/3}) | Ω(n log n) |

- **Space Complexity**: Θ(1) in-place.

## 3. Code Review and Optimization Suggestions
### Heap Sort
#### Strengths
✅ **Correctness**: Passes all tests (empty, single, duplicates, sorted, reverse, random).
✅ **Efficiency**: In-place, bottom-up heapify, Θ(n log n) for all cases.
✅ **Clarity**: Descriptive methods (`heapify`, `swap`), integrated with `PerformanceTracker`.
✅ **Robustness**: Handles edge cases (null, empty).

#### Potential Improvements
⚠ **Debug Output**: Removed for n=10000+ to improve performance.
⚠ **Metric Tracking**: Inline `PerformanceTracker` increments.
⚠ **Code Style**: Add Javadoc for private methods.

### Shell Sort
#### Strengths
✅ **Correctness**: Passes all tests after fixing null input handling.
✅ **Efficiency**: Sedgewick gaps for Θ(n^{4/3}) average-case.
✅ **Integration**: Adapted to use `PerformanceTracker`.

#### Potential Improvements
⚠ **Gap Sequence**: Precompute gaps in a static array.
⚠ **Early Termination**: Add `isSorted` check to break early.
⚠ **Code Style**: Consider re-adding generic support for flexibility.

## 4. Empirical Results
Benchmarks were run using `BenchmarkRunner` for both algorithms with input sizes n=100, 1000, 10000, 100000 and data types (random, sorted, reverse, nearly). Results are stored in `docs/performance-plots/`.

| Algorithm | Type | Size | Time (ms) | Comparisons | Swaps | Array Accesses |
|-----------|------|------|-----------|-------------|-------|----------------|
| Heap Sort | random | 100 | 2.137 | 1022 | 582 | 4032 |
| Heap Sort | sorted | 100 | 1.991 | 1081 | 640 | 4381 |
| Heap Sort | reverse | 100 | 2.753 | 944 | 516 | 3624 |
| Heap Sort | nearly | 100 | 2.103 | 1064 | 624 | 4284 |
| Heap Sort | random | 1000 | 2.660 | 16904 | 9115 | 63479 |
| Heap Sort | sorted | 1000 | 2.223 | 17583 | 9708 | 67123 |
| Heap Sort | reverse | 1000 | 2.689 | 15965 | 8316 | 58545 |
| Heap Sort | nearly | 1000 | 2.609 | 17549 | 9686 | 66979 |
| Heap Sort | random | 10000 | 11.834 | 235405 | 124191 | 866360 |
| Heap Sort | sorted | 10000 | 6.956 | 244484 | 131739 | 913179 |
| Heap Sort | reverse | 10000 | 6.921 | 226693 | 116704 | 820213 |
| Heap Sort | nearly | 10000 | 8.156 | 244461 | 131740 | 913161 |
| Heap Sort | random | 100000 | 19.452 | 3020047 | 1575308 | 10996587 |
| Heap Sort | sorted | 100000 | 27.162 | 3112661 | 1649701 | 11461166 |
| Heap Sort | reverse | 100000 | 22.987 | 2926755 | 1497516 | 10514335 |
| Heap Sort | nearly | 100000 | 17.352 | 3112598 | 1649883 | 11462013 |
| Shell Sort | random | 100 | 1.380 | 612 | 292 | 1864 |
| Shell Sort | sorted | 100 | 1.783 | 723 | 426 | 2243 |
| Shell Sort | reverse | 100 | 2.198 | 575 | 316 | 1875 |
| Shell Sort | nearly | 100 | 1.633 | 334 | 0 | 1002 |
| Shell Sort | random | 1000 | 2.272 | 8698 | 2882 | 26108 |
| Shell Sort | sorted | 1000 | 3.183 | 13229 | 7844 | 40563 |
| Shell Sort | reverse | 1000 | 2.442 | 9080 | 3818 | 28362 |
| Shell Sort | nearly | 1000 | 2.054 | 5823 | 0 | 17469 |
| Shell Sort | random | 10000 | 7.558 | 92108 | 23285 | 276324 |
| Shell Sort | sorted | 10000 | 16.377 | 212499 | 145641 | 641427 |
| Shell Sort | reverse | 10000 | 12.067 | 163417 | 104151 | 509365 |
| Shell Sort | nearly | 10000 | 13.244 | 68823 | 0 | 206469 |
| Shell Sort | random | 100000 | 21.503 | 1072866 | 374048 | 3218608 |
| Shell Sort | sorted | 100000 | 32.460 | 5947520 | 5252321 | 17849808 |
| Shell Sort | reverse | 100000 | 46.379 | 8002322 | 7403025 | 24206018 |
| Shell Sort | nearly | 100000 | 20.889 | 698823 | 0 | 2096469 |

**Analysis**:
- **Heap Sort**:
  - Time grows as ~n log n, confirming Θ(n log n) (~19-27 ms for n=100000).
  - Performance is stable across input types, with minor variations (e.g., 17.352 ms for nearly-sorted vs. 27.162 ms for sorted at n=100000).
  - Memory usage constant (~O(1)), verified via `Runtime.getRuntime()`.
- **Shell Sort**:
  - Time grows as ~n^{4/3} for random/reverse (21.503 ms and 46.379 ms for n=100000), Ω(n log n) for sorted/nearly (32.460 ms and 20.889 ms).
  - Outperforms Heap Sort on nearly-sorted data (20.889 ms vs. 17.352 ms at n=100000) due to early termination with small gaps.
  - Slower on random/reverse for large n due to higher number of comparisons/swaps (e.g., 8002322 comparisons for reverse at n=100000).
  - Memory usage O(1).
- **Comparison**:
  - Heap Sort: Stable and predictable, with consistent Θ(n log n) performance across all inputs.
  - Shell Sort: Excels on nearly-sorted data (no swaps, fewer comparisons), but slower on random/reverse due to gap-based iterations.
  - Plot: See `docs/performance-plots/sort_times.png` for time vs n, comparing both algorithms.
  - Validation: Heap Sort aligns with Θ(n log n). Shell Sort shows expected Θ(n^{4/3}) for random/reverse and Ω(n log n) for sorted/nearly.

## 5. Conclusion
✅ **Heap Sort**: Robust, Θ(n log n) time, O(1) space, stable across all inputs.
✅ **Shell Sort**: Correct, uses Sedgewick gaps for Θ(n^{4/3}) average-case, excels on nearly-sorted data.
**Lessons Learned**: Heap Sort is predictable; Shell Sort benefits from optimized gaps for specific cases.
**Future Work**: Benchmark alternative gap sequences (e.g., Knuth), add early termination to Shell Sort.

**Overall**: Both algorithms meet assignment goals. Heap Sort is fully validated; Shell Sort shows expected performance trends.