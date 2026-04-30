# 3n + 1 Problem — Largest Cycle in Range

Problem: Given a pair of integers i and j (or multiple pairs, one per line), compute the maximum 3n+1 (Collatz) cycle length for all integers between i and j inclusive. All input integers satisfy 0 < n < 10000.

Constraints
- Each integer i and j: 1 .. 9999
- Input: either a single pair `i j` (single range) or multiple pairs, one pair per line (read until EOF)

How constraints affect the solution
- Because inputs are below 10000, a straightforward simulation per number is feasible. However, values reached during the Collatz sequence may exceed the starting value, so use a 64-bit type for intermediate values.

Algorithm
1. For each pair (i, j) preserve the original order for output but iterate over the inclusive range from min(i,j) to max(i,j).
2. For each number x in that range compute its Collatz cycle length:
   - count steps until x becomes 1, applying n -> n/2 (if even) or 3n+1 (if odd).
   - use `long` for intermediate values.
   - optional memoization: store cycle lengths for numbers up to a reasonable limit to speed repeated queries.
3. Track the maximum cycle length across the range and print the original i, j and the maximum.

Time & Space Complexity
- Time: worst-case O(R * L) where R = |j-i|+1 (range size) and L = average cycle length. For inputs <10000 this is effectively fast enough for contest limits. With memoization, repeated calculations are reduced and practical time approaches O(R + M) where M is memo size.
- Space: O(M) for memoization (we keep an int[] cache of size 1_000_000 in the implementation; adjust if needed). Without memoization space is O(1) aside from input buffering.

Edge cases
- i == j: handle single number range.
- i > j: swap bounds for iteration but print in original order.
- Very small values (1) and typical sample pairs.

Sample Input
```
1 10
100 200
201 210
900 1000
```

Expected Output (format: i j maxCycle)
```
1 10 20
100 200 125
201 210 89
900 1000 174
```

Files
- Solution.java — Java implementation (fast I/O, memoization). 

Run
```bash
javac -d . problems/3n-plus-1/Solution.java
java -cp . problems.three_n_plus_1.Solution < problems/3n-plus-1/input.txt
```
