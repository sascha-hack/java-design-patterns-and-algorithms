package com.sadevio.practice.arraysandstrings.reversestring;

import java.util.Arrays;

/**
 * Console demo for the reverse-string practice problem.
 */
public class ReverseStringDemo {

    /**
     * Runs the reverse-string examples from the problem statement.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Solution solution = new Solution();

        char[] hello = {'h', 'e', 'l', 'l', 'o'};
        solution.reverseString(hello);
        System.out.println(Arrays.toString(hello));

        char[] hannah = {'H', 'a', 'n', 'n', 'a', 'h'};
        solution.reverseString(hannah);
        System.out.println(Arrays.toString(hannah));
    }
}
