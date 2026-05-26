import java.io.*;
import java.util.*;

public class Solution {
    static class Job { int t; int s; int idx; Job(int t,int s,int idx){this.t=t;this.s=s;this.idx=idx;} }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int cases;
        try { cases = fs.nextInt(); } catch (EOFException e) { return; }
        for (int cs = 0; cs < cases; cs++) {
            int n = fs.nextInt();
            List<Job> jobs = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                int t = fs.nextInt();
                int s = fs.nextInt();
                jobs.add(new Job(t,s,i));
            }

            jobs.sort((a,b) -> {
                long lhs = (long)a.s * b.t;
                long rhs = (long)b.s * a.t;
                if (lhs == rhs) return Integer.compare(a.idx, b.idx);
                return -Long.compare(lhs, rhs); // descending by s/t
            });

            for (int i = 0; i < jobs.size(); i++) {
                if (i>0) out.print(' ');
                out.print(jobs.get(i).idx);
            }
            out.println();
            if (cs != cases-1) out.println();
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
