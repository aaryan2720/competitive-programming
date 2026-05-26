import java.io.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        try {
            while (true) {
                String a = fs.next();
                String b = fs.next();

                if (a.equals("0") && b.equals("0")) break;

                int carries = countCarries(a, b);
                if (carries == 0) out.println("No carry operation.");
                else if (carries == 1) out.println("1 carry operation.");
                else out.println(carries + " carry operations.");
            }
        } catch (EOFException eof) {
        }

        out.flush();
    }

    private static int countCarries(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        int count = 0;

        while (i >= 0 || j >= 0) {
            int da = i >= 0 ? a.charAt(i) - '0' : 0;
            int db = j >= 0 ? b.charAt(j) - '0' : 0;
            if (da + db + carry >= 10) {
                count++;
                carry = 1;
            } else {
                carry = 0;
            }
            i--;
            j--;
        }

        return count;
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
    }
}