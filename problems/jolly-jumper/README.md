# Jolly Jumpers

Problem: Given a number of sequences, determine whether each one is a jolly jumper.

A sequence of length `n` is jolly if the absolute differences between successive elements contain every value from `1` to `n - 1` exactly once.

Input format
- Repeated test cases until EOF.
- Each test case starts with an integer `n`.
- The next `n` integers are the sequence values.

Sample Input
```
4 1 4 2 3
5 1 4 2 -1 6
```

Expected Output
```
Jolly
Not jolly
```

Run
```bash
javac problems/jolly-jumper/Solution.java
Get-Content problems/jolly-jumper/input.txt | java -cp problems/jolly-jumper Solution
```
