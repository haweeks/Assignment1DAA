package algo;

import org.junit.jupiter.api.Test;
import util.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class QuickSortTest {
    @Test
    void randomArrays() {
        Random rnd = new Random(2);
        for (int t = 0; t < 10; t++) {
            int[] a = rnd.ints(500).toArray();
            int[] b = a.clone();
            Arrays.sort(b);
            Metrics m = new Metrics();
            new QuickSort(123).sort(a, m);
            assertArrayEquals(b, a);
            assertTrue(m.maxDepth <= 2 * (int)(Math.log(a.length)/Math.log(2)) + 10);
        }
    }
}
