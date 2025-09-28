package algo;

import org.junit.jupiter.api.Test;
import util.Metrics;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {
    @Test
    void smallMatchesBruteforce() {
        Random rnd = new Random(4);
        for (int n = 2; n <= 200; n += 17) {
            ClosestPair.Point[] pts = new ClosestPair.Point[n];
            for (int i = 0; i < n; i++) pts[i] = new ClosestPair.Point(rnd.nextDouble(), rnd.nextDouble());
            Metrics m = new Metrics();
            double fast = new ClosestPair().solve(pts, m);
            double brute = bruteForce(pts);
            assertEquals(brute, fast, 1e-9);
        }
    }

    private double bruteForce(ClosestPair.Point[] pts) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i + 1; j < pts.length; j++) {
                double dx = pts[i].x - pts[j].x;
                double dy = pts[i].y - pts[j].y;
                double d = Math.hypot(dx, dy);
                if (d < best) best = d;
            }
        }
        return best;
    }
}
