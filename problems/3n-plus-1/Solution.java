import java.io.*;
import java.util.*;

/**
 * Solution for 3n+1 (Collatz) largest cycle in range.
 *
 * Input: either a single pair `i j` (one range) or multiple pairs, one pair per line.
 * Output: for each input pair prints: "i j maxCycle" preserving the original i and j order.
 */
public class Solution {
    private static final int CACHE_SIZE = 1_000_000;
    private static final int[] cache = new int[CACHE_SIZE];

    static {
        cache[1] = 1;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        try {
            // The scanner reads tokens; this loop supports both a single pair
            // (two integers) or many pairs until EOF (multiple lines).
            while (true) {
                int a = fs.nextInt();
                int b = fs.nextInt();
                int i = a, j = b;
                int start = Math.min(i, j);
                int end = Math.max(i, j);
                int maxCycle = 0;
                for (int n = start; n <= end; n++) {
                    int cl = cycleLength(n);
                    if (cl > maxCycle) maxCycle = cl;
                }
                out.println(i + " " + j + " " + maxCycle);
                // If input contained only a single pair, the next call to nextInt()
                // will throw EOFException and we'll exit gracefully.
            }
        } catch (EOFException eof) {
            // finished reading
        }
        out.flush();
    }

    private static int cycleLength(long n) {
        if (n < CACHE_SIZE && cache[(int) n] != 0) return cache[(int) n];
        long original = n;
        int count = 0;
        List<Long> seq = new ArrayList<>();
        while (true) {
            if (n < CACHE_SIZE && cache[(int) n] != 0) {
                count += cache[(int) n];
                break;
            }
            seq.add(n);
            count++;
            if (n % 2 == 0) n = n / 2;
            else n = 3 * n + 1;
        }
        // fill cache
        int cur = count;
        for (Long v : seq) {
            if (v < CACHE_SIZE) {
                int vi = (int) (long) v;
                if (cache[vi] == 0) cache[vi] = cur;
            }
            cur--;
        }
        if (original < CACHE_SIZE) return cache[(int) original];
        return count;
    }

    // FastScanner using BufferedReader
    static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;

        FastScanner(InputStream is) {
            br = new BufferedReader(new InputStreamReader(is));
        }

        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                String line = br.readLine();
                if (line == null) throw new EOFException();
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }

        int nextInt() throws IOException { return Integer.parseInt(next()); }
        long nextLong() throws IOException { return Long.parseLong(next()); }
        String nextLine() throws IOException { return br.readLine(); }
    }
}
