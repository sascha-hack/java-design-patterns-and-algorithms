# Arrays and Strings Practice

This area contains interview-style practice problems focused on arrays and strings. Each problem should include:

- a small, focused `Solution` class;
- JavaDoc explaining the chosen approach;
- unit tests for typical and edge cases;
- a short explanation of alternatives and tradeoffs.

## Reverse String

Package:

```text
com.sadevio.practice.arraysandstrings.reversestring
```

Problem:

Write a function that reverses a string. The input string is given as an array of characters `s`. Modify the input array in place and use `O(1)` extra memory.

Examples:

```text
Input:  ['h', 'e', 'l', 'l', 'o']
Output: ['o', 'l', 'l', 'e', 'h']

Input:  ['H', 'a', 'n', 'n', 'a', 'h']
Output: ['h', 'a', 'n', 'n', 'a', 'H']
```

### Implementation

The best solution is the two-pointer swap:

1. Start `left` at the beginning of the array.
2. Start `right` at the end of the array.
3. Swap `s[left]` and `s[right]`.
4. Move `left` forward and `right` backward.
5. Stop when the pointers meet or cross.

Why this is the preferred solution:

- It modifies the original array directly.
- It uses only one temporary `char` variable.
- It runs in linear time, `O(n)`.
- It uses constant extra memory, `O(1)`.
- It is easy to reason about for odd and even length arrays.

### Alternative Approaches

Using an extra array:

- Copy characters into a new array in reverse order.
- This is simple, but it uses `O(n)` extra memory, so it does not satisfy the constraint.

Using library helpers:

- Converting to `StringBuilder` and calling `reverse()` is convenient for normal application code.
- It creates additional objects and does not modify the original `char[]` directly.

Using recursion:

- Recursively swap the outer characters and move inward.
- It still performs the same logical swaps, but it uses call-stack memory, so it is not `O(1)` extra memory.

### Run This Example

Run the unit tests:

```bash
./gradlew test --tests com.sadevio.practice.arraysandstrings.reversestring.SolutionTest
```

Run the console demo:

```bash
./gradlew classes
java -cp build/classes/java/main com.sadevio.practice.arraysandstrings.reversestring.ReverseStringDemo
```

## Squares of a Sorted Array

Package:

```text
com.sadevio.practice.arraysandstrings.squaresofsortedarray
```

Problem:

Given an integer array `nums` sorted in non-decreasing order, return an array of the squares of each number sorted in non-decreasing order.

Examples:

```text
Input:  [-4, -1, 0, 3, 10]
Output: [0, 1, 9, 16, 100]

Input:  [-7, -3, 2, 3, 11]
Output: [4, 9, 9, 49, 121]
```

### Implementation

The optimal solution uses two pointers and fills the output array from the end:

1. Start `left` at index `0`.
2. Start `right` at index `nums.length - 1`.
3. Compare `nums[left] * nums[left]` with `nums[right] * nums[right]`.
4. Put the larger square at the current last open position in the result array.
5. Move the pointer that produced the larger square.
6. Continue until the result array is filled.

Why this works:

- The input is sorted, so the largest square must come from one of the two ends.
- Negative numbers with large absolute values are on the left.
- Positive numbers with large values are on the right.
- Filling from right to left keeps the result sorted without calling a sorting algorithm.

Complexity:

- Time: `O(n)`
- Extra space: `O(n)` for the returned result array

### Alternative Approaches

Square and sort:

- Square every number, then sort the result.
- This is simple but costs `O(n log n)` time because of sorting.

Split negatives and non-negatives:

- Square the negative portion and positive portion separately, then merge them.
- This can also be `O(n)`, but it is more code than the two-pointer end-comparison approach.

### Run This Example

Run the unit tests:

```bash
./gradlew test --tests com.sadevio.practice.arraysandstrings.squaresofsortedarray.SolutionTest
```

Run the console demo:

```bash
./gradlew classes
java -cp build/classes/java/main com.sadevio.practice.arraysandstrings.squaresofsortedarray.SquaresOfSortedArrayDemo
```
