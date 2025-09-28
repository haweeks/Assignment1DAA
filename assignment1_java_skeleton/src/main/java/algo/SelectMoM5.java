package algo;

import util.Metrics;
import util.DepthTracker;
import util.Partition;
import java.util.Arrays;

public class SelectMoM5 {
    public int select(int[] a, int k, Metrics m) {
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of bounds");
        return selectRange(a, 0, a.length - 1, k, m);
    }

    private int selectRange(int[] a, int lo, int hi, int k, Metrics m) {
        try (DepthTracker dt = new DepthTracker(m)) {
            while (true) {
                if (lo == hi) return a[lo];
                int pivotIndex = medianOfMedians(a, lo, hi, m);
                int p = util.Partition.partition(a, lo, hi, pivotIndex, m);
                if (k == p) return a[p];
                if (k < p) {
                    hi = p - 1; // prefer smaller side implicitly via loop
                } else {
                    lo = p + 1;
                }
            }
        }
    }

    private int medianOfMedians(int[] a, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n <= 5) {
            Arrays.sort(a, lo, hi + 1); // small sort; counts not tracked for simplicity
            return lo + n/2;
        }
        int numGroups = (n + 4)/5;
        for (int i = 0; i < numGroups; i++) {
            int start = lo + i*5;
            int end = Math.min(start + 4, hi);
            Arrays.sort(a, start, end + 1);
            int median = start + (end - start)/2;
            util.Partition.swap(a, lo + i, median);
        }
        // Recursively find median of the first numGroups elements now sitting at lo..lo+numGroups-1
        return selectRangeIndex(a, lo, lo + numGroups - 1, lo + numGroups/2, m);
    }

    private int selectRangeIndex(int[] a, int lo, int hi, int idx, Metrics m) {
        // auxiliary to return index of element at order idx in a[lo..hi]
        while (true) {
            if (lo == hi) return lo;
            int pivotIndex = medianOfMedians(a, lo, hi, m);
            int p = util.Partition.partition(a, lo, hi, pivotIndex, m);
            if (idx == p) return p;
            if (idx < p) hi = p - 1;
            else lo = p + 1;
        }
    }
}
