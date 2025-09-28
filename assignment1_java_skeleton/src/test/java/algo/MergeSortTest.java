package algo;

import org.junit.jupiter.api.Test;
import util.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {
    @Test
    void randomArrays() {
        Random rnd = new Random(1);
        for (int t = 0; t < 10; t++) {
            int[] a = rnd.ints(500).toArray();
            int[] b = a.clone();
            Arrays.sort(b);
            Metrics m = new Metrics();
            new MergeSort(24).sort(a, m);
            assertArrayEquals(b, a);
        }
    }
}
