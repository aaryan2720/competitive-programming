import java.io.*;

public class Solution {
    private static final String[] ROWS = {
        "`1234567890-=",
        "QWERTYUIOP[]\\",
        "ASDFGHJKL;'",
        "ZXCVBNM,./"
    };

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        String line;
        while ((line = br.readLine()) != null) {
            StringBuilder decoded = new StringBuilder();
            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (ch == ' ') {
                    decoded.append(' ');
                } else {
                    decoded.append(leftNeighbor(ch));
                }
            }
            out.println(decoded);
        }

        out.flush();
    }

    private static char leftNeighbor(char ch) {
        for (String row : ROWS) {
            int idx = row.indexOf(ch);
            if (idx > 0) return row.charAt(idx - 1);
        }
        return ch;
    }
}
