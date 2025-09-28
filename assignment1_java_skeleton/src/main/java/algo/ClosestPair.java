package algo;

import util.Metrics;
import util.DepthTracker;
import java.util.*;

public class ClosestPair {
    public static class Point {
        public final double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public double solve(Point[] pts, Metrics m) {
        Point[] px = pts.clone();
        Arrays.sort(px, Comparator.comparingDouble(p -> p.x));
        Point[] py = px.clone();
        Arrays.sort(py, Comparator.comparingDouble(p -> p.y));
        return rec(px, py, 0, px.length, m);
    }

    private double rec(Point[] px, Point[] py, int lo, int hi, Metrics m) {
        try (DepthTracker dt = new DepthTracker(m)) {
            int n = hi - lo;
            if (n <= 3) return brute(px, lo, hi, m);
            int mid = lo + n/2;
            double midx = px[mid].x;

            // Split py into pyl, pyr maintaining y-order
            Point[] pyl = new Point[mid - lo];
            Point[] pyr = new Point[hi - mid];
            int il = 0, ir = 0;
            for (Point p : py) {
                if (p.x < midx || (p.x == midx && indexOf(px, lo, mid, p) != -1)) {
                    if (indexOf(px, lo, mid, p) != -1) pyl[il++] = p;
                } else {
                    if (indexOf(px, mid, hi, p) != -1) pyr[ir++] = p;
                }
            }
            double dl = rec(px, pyl, lo, mid, m);
            double dr = rec(px, pyr, mid, hi, m);
            double d = Math.min(dl, dr);

            // Build strip
            List<Point> strip = new ArrayList<>();
            for (Point p : py) {
                if (Math.abs(p.x - midx) < d) strip.add(p);
            }
            // Check up to next 7 points
            double best = d;
            for (int i = 0; i < strip.size(); i++) {
                for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < best; j++) {
                    m.comparisons++;
                    double dist = dist(strip.get(i), strip.get(j));
                    if (dist < best) best = dist;
                }
            }
            return best;
        }
    }

    private int indexOf(Point[] arr, int lo, int hi, Point p) {
        for (int i = lo; i < hi; i++) if (arr[i] == p) return i;
        return -1;
    }

    private double brute(Point[] px, int lo, int hi, Metrics m) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = lo; i < hi; i++) {
            for (int j = i + 1; j < hi; j++) {
                m.comparisons++;
                double d = dist(px[i], px[j]);
                if (d < best) best = d;
            }
        }
        return best;
    }

    private double dist(Point a, Point b) {
        double dx = a.x - b.x, dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }
}
