package problems.minesweeper;

import java.io.*;
import java.util.*;

public class Solution {
    private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int field = 1;
        boolean first = true;

        while (true) {
            int n;
            try {
                n = fs.nextInt();
            } catch (EOFException eof) {
                break;
            }
            int m = fs.nextInt();
            if (n == 0 && m == 0) break;

            char[][] grid = new char[n][m];
            for (int i = 0; i < n; i++) {
                String row = fs.next();
                grid[i] = row.toCharArray();
            }

            if (!first) out.println();
            first = false;
            out.println("Field #" + field + ":");

            for (int r = 0; r < n; r++) {
                StringBuilder line = new StringBuilder();
                for (int c = 0; c < m; c++) {
                    if (grid[r][c] == '*') {
                        line.append('*');
                    } else {
                        int count = 0;
                        for (int k = 0; k < 8; k++) {
                            int nr = r + DR[k];
                            int nc = c + DC[k];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == '*') {
                                count++;
                            }
                        }
                        line.append(count);
                    }
                }
                out.println(line);
            }
            field++;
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
