# Shoemaker's Problem

Problem: A shoemaker has N jobs. For each job i the time required is Ti (days) and the fine per day of delay is Si (cents). The shoemaker can do one job per day and wants to schedule the jobs to minimize the total fine. Print the order of job indices (1-based) that yields minimal total fine. If multiple orders tie, print the lexicographically smallest order.

Input
- First line: number of test cases `C`.
- Blank line.
- Each test case: first line `N` (1 ≤ N ≤ 1000), followed by N pairs of integers `Ti Si` (1 ≤ Ti ≤ 1000, 1 ≤ Si ≤ 10000). Tokens may be separated by spaces or newlines. Test cases separated by a blank line.

Algorithm
- The optimal order is obtained by sorting jobs by decreasing ratio `Si/Ti`. To avoid floating point, compare two jobs a and b by `a.S * b.T` vs `b.S * a.T`. If equal, prefer smaller original index to satisfy lexicographic tie-break.

Complexity
- Time: O(N log N) per test (sorting). Space: O(N).

Output
- For each test, print the job indices in order on a single line separated by spaces. Separate outputs of consecutive tests by a blank line.

Files
- `Solution.java` — Java implementation.
- `input.txt` — sample input.
