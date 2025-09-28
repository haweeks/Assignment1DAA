package algo;

import util.Metrics;
import util.DepthTracker;
import java.util.Arrays;

public class MergeSort {
    private final int cutoff;
    public MergeSort(int cutoff) { this.cutoff = Math.max(0, cutoff); }

    public void sort(int[] a, Metrics m) {
        int[] tmp = new int[a.length];
        m.allocations++; // one reusable buffer
        sortRec(a, 0, a.length, tmp, m);
    }

    private void sortRec(int[] a, int lo, int hi, int[] tmp, Metrics m) {
        try (DepthTracker dt = new DepthTracker(m)) {
            int n = hi - lo;
            if (n <= cutoff) { insertion(a, lo, hi, m); return; }
            int mid = lo + n/2;
            sortRec(a, lo, mid, tmp, m);
            sortRec(a, mid, hi, tmp, m);
            merge(a, lo, mid, hi, tmp, m);
        }
    }

    private void insertion(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i < hi; i++) {
            int key = a[i], j = i - 1;
            while (j >= lo) {
                m.comparisons++;
                if (a[j] <= key) break;
                a[j+1] = a[j];
                j--;
            }
            a[j+1] = key;
        }
    }

    private void merge(int[] a, int lo, int mid, int hi, int[] tmp, Metrics m) {
        int i = lo, j = mid, k = 0;
        while (i < mid && j < hi) {
            m.comparisons++;
            if (a[i] <= a[j]) tmp[k++] = a[i++];
            else tmp[k++] = a[j++];
        }
        while (i < mid) tmp[k++] = a[i++];
        while (j < hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, 0, a, lo, k);
    }
}
