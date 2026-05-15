package com.sadevio.practice.arraysandstrings.squaresofsortedarray;

/**
 * Solves the "Squares of a Sorted Array" problem.
 *
 * <p>The input array is already sorted, but squaring negative values can move
 * the largest results to the beginning of the array. The two-pointer approach
 * compares the absolute values at both ends and writes the larger square into
 * the result array from right to left.</p>
 *
 * <p>Time complexity: {@code O(n)}. Extra space complexity: {@code O(n)} for
 * the required output array.</p>
 */
public class Solution {

    /**
     * Returns the squares of the input values sorted in non-decreasing order.
     *
     * @param nums sorted input array
     * @return sorted array containing each input value squared
     */
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;

        for (int position = nums.length - 1; position >= 0; position--) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[position] = leftSquare;
                left++;
            } else {
                result[position] = rightSquare;
                right--;
            }
        }

        return result;
    }
}
