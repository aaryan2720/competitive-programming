import java.io.*;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String a;
        String b;
        StringBuilder out = new StringBuilder();
        while ((a = br.readLine()) != null) {
            b = br.readLine();
            if (b == null) break; // incomplete pair
            int[] ca = new int[256];
            int[] cb = new int[256];
            for (int i = 0; i < a.length(); i++) ca[a.charAt(i)]++;
            for (int i = 0; i < b.length(); i++) cb[b.charAt(i)]++;
            StringBuilder line = new StringBuilder();
            for (int ch = 0; ch < 256; ch++) {
                int times = Math.min(ca[ch], cb[ch]);
                for (int t = 0; t < times; t++) line.append((char) ch);
            }
            out.append(line).append('\n');
        }
        System.out.print(out.toString());
    }
}
