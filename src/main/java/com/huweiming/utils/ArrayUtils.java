package com.huweiming.utils;

import java.util.Arrays;

/**
 * Utility class for array operations.
 */
public final class ArrayUtils {

    private ArrayUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static boolean isEmpty(Object[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isNotEmpty(Object[] array) {
        return !isEmpty(array);
    }

    public static <T> boolean contains(T[] array, T element) {
        if (isEmpty(array)) return false;
        for (T item : array) {
            if (item == null && element == null) return true;
            if (item != null && item.equals(element)) return true;
        }
        return false;
    }

    public static int[] reverse(int[] array) {
        if (array == null) return null;
        int[] result = Arrays.copyOf(array, array.length);
        for (int i = 0, j = result.length - 1; i < j; i++, j--) {
            int temp = result[i];
            result[i] = result[j];
            result[j] = temp;
        }
        return result;
    }

    public static <T> T[] subArray(T[] array, int startInclusive, int endExclusive) {
        if (array == null) return null;
        return Arrays.copyOfRange(array, startInclusive, endExclusive);
    }

    public static int indexOf(int[] array, int value) {
        if (array == null) return -1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) return i;
        }
        return -1;
    }
}
