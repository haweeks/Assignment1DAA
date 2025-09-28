package app;

import algo.MergeSort;
import algo.QuickSort;
import algo.SelectMoM5;
import algo.ClosestPair;
import algo.ClosestPair.Point;
import util.Metrics;
import util.CsvWriter;

import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        Args a = Args.parse(args);
        Metrics m = new Metrics();
        if (a.csv != null) {
            try (CsvWriter w = new CsvWriter(new File(a.csv))) {
                w.writeHeader();
                for (int trial = 1; trial <= a.trials; trial++) {
                    long seed = a.seed == 0 ? new Random().nextLong() : a.seed + trial;
                    long ms = runOnce(a, m, seed);
                    w.append(a.algo, a.n, trial, ms, m, seed);
                }
            }
        } else {
            for (int trial = 1; trial <= a.trials; trial++) {
                long seed = a.seed == 0 ? new Random().nextLong() : a.seed + trial;
                long ms = runOnce(a, m, seed);
                System.out.printf("%s n=%d trial=%d ms=%d depth=%d cmp=%d alloc=%d seed=%d%n",
                        a.algo, a.n, trial, ms, m.maxDepth, m.comparisons, m.allocations, seed);
            }
        }
    }

    static long runOnce(Args a, Metrics m, long seed) {
        m.reset();
        Random rnd = new Random(seed);
        long t0 = System.currentTimeMillis();
        switch (a.algo) {
            case "mergesort": {
                int[] arr = rnd.ints(a.n).toArray();
                new MergeSort(24).sort(arr, m);
                break;
            }
            case "quicksort": {
                int[] arr = rnd.ints(a.n).toArray();
                new QuickSort(seed).sort(arr, m);
                break;
            }
            case "select": {
                int[] arr = rnd.ints(a.n).toArray();
                int k = a.n / 2;
                int val = new SelectMoM5().select(arr, k, m);
                // touch value to avoid DCE
                if (a.n == -1) System.out.println(val);
                break;
            }
            case "closest": {
                ClosestPair.Point[] pts = new ClosestPair.Point[a.n];
                for (int i = 0; i < a.n; i++) pts[i] = new Point(rnd.nextDouble(), rnd.nextDouble());
                double d = new ClosestPair().solve(pts, m);
                if (a.n == -1 && d < 0) System.out.println(d);
                break;
            }
            default: throw new IllegalArgumentException("Unknown algo: " + a.algo);
        }
        long t1 = System.currentTimeMillis();
        return t1 - t0;
    }

    static class Args {
        String algo = "mergesort";
        int n = 10000;
        int trials = 3;
        String csv = null;
        long seed = 0L;

        static Args parse(String[] args) throws IOException {
            Args a = new Args();
            for (int i = 0; i < args.length; i++) {
                switch (args[i]) {
                    case "--algo": a.algo = args[++i]; break;
                    case "--n": a.n = Integer.parseInt(args[++i]); break;
                    case "--trials": a.trials = Integer.parseInt(args[++i]); break;
                    case "--csv": a.csv = args[++i]; break;
                    case "--seed": a.seed = Long.parseLong(args[++i]); break;
                    default: throw new IOException("Unknown arg: " + args[i]);
                }
            }
            return a;
        }
    }
}
