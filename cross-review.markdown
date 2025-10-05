# Cross-Review Summary

**Heap Sort**:
- **Implementation**: In-place, bottom-up heapify, Θ(n log n) time, O(1) space.
- **Performance**: Stable (~19-27 ms for n=100000). Benchmarks confirm Θ(n log n) (see `docs/performance-plots/sort_times.png`).
- **Strengths**: Robust, handles edge cases, clean code with `PerformanceTracker`.
- **Improvements**: Inline metric tracking, add Javadoc.

**Shell Sort**:
- **Implementation**: In-place, Sedgewick gaps, Θ(n^{4/3}) average, Ω(n log n) best-case.
- **Performance**: Outperforms Heap Sort on nearly-sorted data (~20.889 ms vs. 17.352 ms for n=100000), slower on random/reverse (~46.379 ms for reverse).
- **Strengths**: Correct, efficient Sedgewick gaps, integrated with `PerformanceTracker`.
- **Improvements**: Precompute gaps, add early termination, support generics.

**Comparison**:
- Heap Sort: Predictable, stable for all inputs (~19-27 ms for n=100000).
- Shell Sort: Faster on nearly-sorted/sorted data, less consistent for random/reverse due to gap-based iterations.
- See `docs/performance-plots/sort_times.png` for empirical comparison.

**Optimization**:
- Heap Sort: Fully optimized.
- Shell Sort: Add `isSorted` check, precomputed gap table.