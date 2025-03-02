package com.huweiming.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class ArrayUtilsTest {

    @Test
    public void testIsEmpty() {
        assertTrue(ArrayUtils.isEmpty(null));
        assertTrue(ArrayUtils.isEmpty(new String[]{}));
        assertFalse(ArrayUtils.isEmpty(new String[]{"a"}));
    }

    @Test
    public void testContains() {
        String[] arr = {"a", "b", "c"};
        assertTrue(ArrayUtils.contains(arr, "b"));
        assertFalse(ArrayUtils.contains(arr, "d"));
        assertFalse(ArrayUtils.contains(null, "a"));
    }

    @Test
    public void testReverse() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] reversed = ArrayUtils.reverse(arr);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, reversed);
        assertNull(ArrayUtils.reverse(null));
    }

    @Test
    public void testIndexOf() {
        int[] arr = {10, 20, 30, 40};
        assertEquals(2, ArrayUtils.indexOf(arr, 30));
        assertEquals(-1, ArrayUtils.indexOf(arr, 99));
        assertEquals(-1, ArrayUtils.indexOf(null, 1));
    }
}
