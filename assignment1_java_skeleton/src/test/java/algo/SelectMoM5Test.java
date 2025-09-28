package algo;

import org.junit.jupiter.api.Test;
import util.Metrics;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class SelectMoM5Test {
    @Test
    void compareWithSort() {
        Random rnd = new Random(3);
        for (int t = 0; t < 50; t++) {
            int n = 401;
            int[] a = rnd.ints(n).toArray();
            int[] b = a.clone();
            Arrays.sort(b);
            int k = rnd.nextInt(n);
            Metrics m = new Metrics();
            int ans = new SelectMoM5().select(a, k, m);
            assertEquals(b[k], ans);
        }
    }
}
