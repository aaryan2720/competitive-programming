# Vito's Family

Problem: For each test case, Vito is given the street numbers of his relatives. He wants to choose a house that minimizes the total distance to all relatives. The distance between two street numbers is the absolute difference.

Input
- First line: number of test cases.
- For each test case: one integer `r` for the number of relatives, followed by `r` street numbers.

Algorithm
- The minimum sum of absolute distances is achieved at the median.
- Sort the street numbers, choose the middle value, and sum absolute differences to that median.

Complexity
- Time: O(r log r) per test case due to sorting.
- Space: O(r) to store the street numbers.

Notes on constraints
- `r < 500`, so sorting is easily fast enough.
- Duplicate street numbers are allowed and handled naturally.

Sample Input
```text
2
2
2 4
3
10 8 6
```

Expected Output
```text
2
4
```

Files
- `Solution.java` — Java implementation.
