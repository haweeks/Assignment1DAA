package util;

import java.util.Random;

public class Partition {
    public static int partition(int[] a, int lo, int hi, int pivotIndex, Metrics m) {
        // Lomuto-like partition around pivot value
        int pivot = a[pivotIndex];
        swap(a, pivotIndex, hi);
        int i = lo;
        for (int j = lo; j < hi; j++) {
            m.comparisons++;
            if (a[j] <= pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    public static void swap(int[] a, int i, int j) {
        if (i == j) return;
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    public static void shuffle(int[] a, Random rnd) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            swap(a, i, j);
        }
    }
}
