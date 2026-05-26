# 10035 Primary Arithmetic

Problem: Count the number of carry operations produced when adding two unsigned integers, stopping at `0 0`.

Approach
- Read the two numbers as strings so we can process them digit by digit from right to left.
- Maintain a carry flag for the previous digit position.
- For each position, add the two digits and the incoming carry.
- If the sum is 10 or more, count one carry and keep carry = 1; otherwise set carry = 0.

Algorithm
1. Read pairs of numbers until `0 0`.
2. For each pair, start from the last digit of both numbers.
3. Add the digits plus any carry from the previous step.
4. Increment the carry counter whenever the sum is at least 10.
5. Move one digit left and repeat until both numbers are fully processed.
6. Print the result using the required singular/plural message.

Input format
- Each line contains two unsigned integers.
- The final line is `0 0` and should not be processed.

Output format
- Print one line per pair using one of:
  - `No carry operation.`
  - `1 carry operation.`
  - `X carry operations.`

Sample Input
```text
123 456
555 555
123 594
0 0
```

Expected Output
```text
No carry operation.
3 carry operations.
1 carry operation.
```

Files
- `Solution.java` — token-based Java solution that counts carries from right to left.