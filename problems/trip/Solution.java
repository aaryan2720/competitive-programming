package problems.trip;

import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        try {
            while (true) {
                int n = fs.nextInt();
                long[] cents = new long[n];
                long sum = 0;
                for (int i = 0; i < n; i++) {
                    String s = fs.next();
                    cents[i] = parseMoneyToCents(s);
                    sum += cents[i];
                }

                long low = sum / n;
                long high = low + 1;
                long give = 0, take = 0;
                for (int i = 0; i < n; i++) {
                    if (cents[i] < low) take += (low - cents[i]);
                    else if (cents[i] > high) give += (cents[i] - high);
                }
                long exchange = Math.max(give, take);
                out.println(formatCents(exchange));
            }
        } catch (EOFException eof) {
            // Done
        }
        out.flush();
    }

    private static long parseMoneyToCents(String s) {
        s = s.replaceAll("[$,]", "");
        if (s.startsWith(".")) s = "0" + s;
        if (!s.contains(".")) {
            return Long.parseLong(s) * 100;
        }
        String[] p = s.split("\\.");
        long dollars = 0;
        if (!p[0].isEmpty()) dollars = Long.parseLong(p[0]);
        String centPart = p.length > 1 ? p[1] : "0";
        if (centPart.length() == 1) centPart += "0";
        if (centPart.length() > 2) centPart = centPart.substring(0, 2);
        long cents = Long.parseLong(centPart);
        return dollars * 100 + cents;
    }

    private static String formatCents(long c) {
        long dollars = c / 100;
        long cents = c % 100;
        return String.format("$%d.%02d", dollars, cents);
    }

    // FastScanner for tokenized input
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
