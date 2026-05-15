package com.sadevio.practice.arraysandstrings.squaresofsortedarray;

import java.util.Arrays;

/**
 * Console demo for the squares-of-a-sorted-array practice problem.
 */
public class SquaresOfSortedArrayDemo {

    /**
     * Runs the examples from the problem statement.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] firstExample = {-4, -1, 0, 3, 10};
        System.out.println(Arrays.toString(solution.sortedSquares(firstExample)));

        int[] secondExample = {-7, -3, 2, 3, 11};
        System.out.println(Arrays.toString(solution.sortedSquares(secondExample)));
    }
}
