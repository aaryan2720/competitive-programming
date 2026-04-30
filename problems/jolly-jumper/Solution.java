import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        try {
            while (true) {
                int n = fs.nextInt();
                int[] values = new int[n];
                for (int i = 0; i < n; i++) values[i] = fs.nextInt();

                if (n <= 1) {
                    out.println("Jolly");
                    continue;
                }

                boolean[] seen = new boolean[n];
                boolean jolly = true;
                for (int i = 1; i < n; i++) {
                    int diff = Math.abs(values[i] - values[i - 1]);
                    if (diff < 1 || diff >= n || seen[diff]) { jolly = false; break; }
                    seen[diff] = true;
                }

                out.println(jolly ? "Jolly" : "Not jolly");
            }
        } catch (EOFException eof) {
            // done
        }

        out.flush();
    }

    static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;
        FastScanner(InputStream is) { br = new BufferedReader(new InputStreamReader(is)); }
        String next() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                String line = br.readLine();
                if (line == null) throw new EOFException();
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
        int nextInt() throws IOException { return Integer.parseInt(next()); }
    }
}
