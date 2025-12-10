package exercicio05.utils;


public final class SortUtils {
    private SortUtils() {}

    public static <T> void swap(T[] array, int i, int j) {
        if (i != j) {
            T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static <T extends Comparable<T>> boolean greater(T first, T second) {
        return first.compareTo(second) > 0;
    }
}

