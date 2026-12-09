package de.bht.pr2.lab02.part2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestAlgo {
    int[] testArr;
    int[] sortedArray = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };

    @BeforeEach
    public void returnUnsortedArray() {
        testArr = new int[] { 2, 3, 1, 5, 8, 6, 4, 9, 7, 0 };
    }

    @Test
    void testBubbleSort() {
        assertArrayEquals(sortedArray, BubbleSort.sort(testArr));
    }

    @Test
    void testQuickSort() {
        assertArrayEquals(sortedArray, QuickSort.sort(testArr));
    }

    @Test
    void testInsertionSort()  {
        assertArrayEquals(sortedArray,  InsertionSort.sort(testArr));
    }
}
