package util;

public class DepthTracker implements AutoCloseable {
    private final Metrics m;
    public DepthTracker(Metrics m) { this.m = m; m.incDepth(); }
    @Override public void close() { m.decDepth(); }
}
