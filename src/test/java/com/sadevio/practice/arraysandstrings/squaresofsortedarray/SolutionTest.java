package com.sadevio.practice.arraysandstrings.squaresofsortedarray;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void sortsSquaresForMixedNegativeAndPositiveNumbers() {
        int[] result = solution.sortedSquares(new int[] {-4, -1, 0, 3, 10});

        assertArrayEquals(new int[] {0, 1, 9, 16, 100}, result);
    }

    @Test
    void sortsSquaresWhenNegativeSideContainsLargestAbsoluteValue() {
        int[] result = solution.sortedSquares(new int[] {-7, -3, 2, 3, 11});

        assertArrayEquals(new int[] {4, 9, 9, 49, 121}, result);
    }

    @Test
    void handlesOnlyNegativeNumbers() {
        int[] result = solution.sortedSquares(new int[] {-5, -4, -2, -1});

        assertArrayEquals(new int[] {1, 4, 16, 25}, result);
    }

    @Test
    void handlesOnlyNonNegativeNumbers() {
        int[] result = solution.sortedSquares(new int[] {0, 1, 2, 3});

        assertArrayEquals(new int[] {0, 1, 4, 9}, result);
    }

    @Test
    void handlesSingleElementArray() {
        int[] result = solution.sortedSquares(new int[] {-10});

        assertArrayEquals(new int[] {100}, result);
    }
}
