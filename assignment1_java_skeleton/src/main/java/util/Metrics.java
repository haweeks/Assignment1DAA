package util;

public class Metrics {
    public long comparisons = 0;
    public long allocations = 0;
    public int maxDepth = 0;
    private int depth = 0;
    public void incDepth() { depth++; if (depth > maxDepth) maxDepth = depth; }
    public void decDepth() { depth--; }
    public void reset() { comparisons = 0; allocations = 0; maxDepth = 0; depth = 0; }
}
