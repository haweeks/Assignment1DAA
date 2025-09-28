# Assignment 1 — Divide and Conquer Algorithms

This repository contains implementations and benchmarks for the following algorithms:
- MergeSort (reusable buffer + insertion cutoff)
- QuickSort (random pivot, recurse on smaller partition)
- Deterministic Select (Median-of-Medians)
- Closest Pair of Points (2D divide & conquer)

**Benchmark CSV:** `metrics_cleaned.csv` (cleaned version)
**Figures:** `figures/runtime_vs_n.png`, `figures/depth_vs_n.png`, `figures/comparisons_vs_n.png`

## Architecture (short)
- **MergeSort:** single reusable buffer for merging and insertion-sort cutoff for small arrays.
- **QuickSort:** randomized pivot; recurse on the smaller partition to bound recursion depth.
- **Deterministic Select:** groups of 5, median-of-medians pivot; recurses only on the required side.
- **Closest Pair:** sort by x, recursive split, check strip by y with ≤7–8 neighbors.

## Recurrence Analysis (short)
- **MergeSort:** T(n)=2T(n/2)+Θ(n) → Θ(n log n) (Master theorem).
- **QuickSort:** average T(n)=Θ(n log n) with randomized pivot; worst-case avoided by randomization and smaller-first recursion.
- **Deterministic Select:** T(n)=T(n/5)+T(7n/10)+Θ(n) → Θ(n) (Median-of-Medians / Akra–Bazzi).
- **Closest Pair:** T(n)=2T(n/2)+Θ(n) → Θ(n log n).

## Summary
Measured runtimes and comparison counts generally match the theoretical growth: sorts ≈ n log n, select ≈ n. Small deviations and occasional zero/low ms readings are due to timer granularity, OS scheduling, cache effects and JVM GC.
