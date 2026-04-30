# Trip — Minimum Money Exchange

Problem: Given a list of expenses for N students, compute the minimum amount of money that must change hands so that each student ends up having paid the same amount (to the nearest cent).

Input format
- First line: an integer `N` (number of students).
- Next `N` lines: one monetary amount per student in dollars and cents (e.g., `10.00`).
- Optionally: multiple datasets can be provided back-to-back; the program reads until EOF.

Algorithm
1. Convert all amounts to integer cents to avoid floating-point rounding issues.
2. Compute `sum = total cents` and compute `low = sum / N` and `high = low + 1`.
   - Let `r = sum % N` be the number of students who must have `high` cents.
3. To minimize money exchanged, compute the total amount that must be given by those who have more than `high`, and the total that must be received by those who have less than `low`.
4. The minimal exchange equals the maximum of those two totals (in cents). Format output as dollars with two decimals.

Time & Space Complexity
- Time: O(N) per dataset (single pass).  Space: O(N) to store the amounts (or O(1) if streaming).

Edge cases
- Amounts given with one decimal (e.g., `10.5`) or zero decimal should be parsed correctly.
- Very small amounts (e.g., `0.01`).

Sample Input
```
3
10.00
20.00
30.00
```

Expected Output
```
$10.00
```

Files
- `Solution.java` — Java implementation (fast I/O, cents arithmetic).
