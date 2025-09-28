package algo;

import util.Metrics;
import util.DepthTracker;
import util.Partition;
import java.util.Random;

public class QuickSort {
    private final Random rnd;
    public QuickSort(long seed) { this.rnd = new Random(seed); }

    public void sort(int[] a, Metrics m) {
        int lo = 0, hi = a.length - 1;
        // Tail-call elimination via while loop
        while (lo < hi) {
            int pivotIndex = lo + rnd.nextInt(hi - lo + 1);
            int p = Partition.partition(a, lo, hi, pivotIndex, m);
            int leftSize = p - lo, rightSize = hi - p;
            // Recurse on smaller side first to bound depth
            if (leftSize < rightSize) {
                try (DepthTracker dt = new DepthTracker(m)) {
                    if (lo < p - 1) sortRange(a, lo, p - 1, m);
                }
                lo = p + 1; // iterate on larger
            } else {
                try (DepthTracker dt = new DepthTracker(m)) {
                    if (p + 1 < hi) sortRange(a, p + 1, hi, m);
                }
                hi = p - 1; // iterate on larger
            }
        }
    }

    private void sortRange(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            int pivotIndex = lo + rnd.nextInt(hi - lo + 1);
            int p = Partition.partition(a, lo, hi, pivotIndex, m);
            int left = p - lo, right = hi - p;
            if (left < right) {
                try (DepthTracker dt = new DepthTracker(m)) {
                    if (lo < p - 1) sortRange(a, lo, p - 1, m);
                }
                lo = p + 1;
            } else {
                try (DepthTracker dt = new DepthTracker(m)) {
                    if (p + 1 < hi) sortRange(a, p + 1, hi, m);
                }
                hi = p - 1;
            }
        }
    }
}
