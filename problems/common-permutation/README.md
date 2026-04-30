# Common Permutation

Problem: For each pair of consecutive lines in the input, output the characters that are common to both lines. Each character should be output as many times as it appears in both strings (the minimum of the two counts). Output characters in ascending ASCII order.

Input format
- Pairs of lines until EOF. Line 1 & 2 form the first pair, line 3 & 4 second, etc.
- Each line contains up to 1000 printable characters.

Example
```
hello
world
abcdefg
xya
```

Expected output
```
lo
a
```

Run
```bash
javac problems/common-permutation/Solution.java
Get-Content problems/common-permutation/input.txt | java -cp problems/common-permutation Solution
```
