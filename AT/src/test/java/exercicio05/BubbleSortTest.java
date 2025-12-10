package exercicio05;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BubbleSortTest {

    private final BubbleSort bubbleSort = new BubbleSort();

    @Test
    void testEmptyArray() {
        Integer[] arr = {};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{}, sorted);
    }

    @Test
    void testSingleElement() {
        Integer[] arr = {5};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{5}, sorted);
    }

    @Test
    void testSortedArray() {
        Integer[] arr = {1, 2, 3, 4, 5};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, sorted);
    }

    @Test
    void testReverseArray() {
        Integer[] arr = {5, 4, 3, 2, 1};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, sorted);
    }

    @Test
    void testRandomArray() {
        Integer[] arr = {3, 1, 4, 5, 2};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, sorted);
    }

    @Test
    void testArrayWithDuplicates() {
        Integer[] arr = {2, 3, 2, 1, 3};
        Integer[] sorted = bubbleSort.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 2, 3, 3}, sorted);
    }
}

