package util;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class CsvWriter implements Closeable, Flushable {
    private final Writer w;
    private boolean header = false;
    public CsvWriter(File f) throws IOException {
        this.w = new OutputStreamWriter(new FileOutputStream(f, true), StandardCharsets.UTF_8);
    }
    public void writeHeader() throws IOException {
        if (!header) {
            w.write("algo,n,trial,ms,depth,comparisons,allocations,seed\n");
            header = true;
        }
    }
    public void append(String algo, int n, int trial, long ms, Metrics m, long seed) throws IOException {
        w.write(algo + "," + n + "," + trial + "," + ms + "," + m.maxDepth + "," + m.comparisons + "," + m.allocations + "," + seed + "\n");
    }
    @Override public void flush() throws IOException { w.flush(); }
    @Override public void close() throws IOException { w.close(); }
}
