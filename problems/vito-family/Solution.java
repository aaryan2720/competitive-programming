import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int t;
        try {
            t = fs.nextInt();
        } catch (EOFException eof) {
            return;
        }

        for (int caseIndex = 0; caseIndex < t; caseIndex++) {
            int r = fs.nextInt();
            int[] homes = new int[r];
            for (int i = 0; i < r; i++) homes[i] = fs.nextInt();

            Arrays.sort(homes);
            int median = homes[r / 2];

            long total = 0;
            for (int home : homes) total += Math.abs(home - median);

            out.println(total);
        }

        out.flush();
    }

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

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }
}
