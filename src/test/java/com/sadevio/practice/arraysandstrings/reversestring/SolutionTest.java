package com.sadevio.practice.arraysandstrings.reversestring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void reversesOddLengthStringInPlace() {
        char[] input = {'h', 'e', 'l', 'l', 'o'};

        solution.reverseString(input);

        assertArrayEquals(new char[] {'o', 'l', 'l', 'e', 'h'}, input);
    }

    @Test
    void reversesEvenLengthStringInPlace() {
        char[] input = {'H', 'a', 'n', 'n', 'a', 'h'};

        solution.reverseString(input);

        assertArrayEquals(new char[] {'h', 'a', 'n', 'n', 'a', 'H'}, input);
    }

    @Test
    void keepsSingleCharacterStringUnchanged() {
        char[] input = {'A'};

        solution.reverseString(input);

        assertArrayEquals(new char[] {'A'}, input);
    }
}
