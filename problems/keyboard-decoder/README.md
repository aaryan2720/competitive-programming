# Keyboard Decoder

Problem: A message was typed one key to the right on a QWERTY keyboard. Decode it by replacing each character with the key immediately to its left.

Input
- Several lines of text.
- Each line may contain digits, spaces, uppercase letters, and punctuation shown on the keyboard.
- Spaces must be preserved.

Algorithm
1. Store the QWERTY rows as strings.
2. For each input character:
   - If it is a space, output a space.
   - Otherwise, find it in the keyboard rows and emit the character immediately to its left.
3. Print the decoded line.

Complexity
- Time: O(L * K) where L is the total number of characters and K is the small keyboard size; effectively O(L).
- Space: O(1).

Sample Input
```text
O S, GOMR YPFSU/
```

Expected Output
```text
I AM FINE TODAY.
```

Files
- `Solution.java` — Java implementation.
