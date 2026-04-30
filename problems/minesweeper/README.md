# Minesweeper Game

Problem: Given a grid with mines marked as `*` and safe cells marked as `.`, replace every safe cell with the number of adjacent mines in the 8 neighboring cells. Output each board as a separate field.

Input format
- Repeated test cases.
- Each case starts with two integers `n` and `m` for rows and columns.
- Next `n` lines contain the grid.
- Input ends with `0 0`.

How the constraints affect the solution
- Each cell only depends on its 8 neighbors, so a direct scan of the board is enough.
- For every safe cell, check at most 8 nearby positions, which keeps the solution efficient even for large boards.

Algorithm
1. Read the board.
2. For each cell:
   - If it is a mine, keep `*`.
   - Otherwise, count how many of the 8 neighboring cells contain `*`.
3. Print the transformed board as `Field #x:`.

Time & Space Complexity
- Time: O(n * m * 8), which is O(n * m).
- Space: O(n * m) to store the board.

Edge cases
- Boards with no mines.
- Boards where every cell is a mine.
- Small boards like `1 x 1`.

Sample Input
```text
4 4
*...
....
.*..
....
0 0
```

Expected Output
```text
Field #1:
*100
2210
1*10
1110
```

Files
- `Solution.java` — Java implementation using fast input and 8-direction scanning.

Run
```bash
javac -d . problems/minesweeper/Solution.java
java -cp . problems.minesweeper.Solution < problems/minesweeper/input.txt
```
