package com.sadevio.practice.arraysandstrings.reversestring;

/**
 * Solves the "Reverse String" array problem.
 *
 * <p>The input is a mutable {@code char[]} and must be reversed in place. The
 * two-pointer approach is the most direct fit because it swaps the first and
 * last characters, then moves both pointers toward the center. This touches
 * each character at most once and uses only one temporary {@code char} for
 * swapping.</p>
 *
 * <p>Time complexity: {@code O(n)}. Extra space complexity: {@code O(1)}.</p>
 */
public class Solution {

    /**
     * Reverses the supplied character array in place.
     *
     * @param s character array to reverse
     */
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}
