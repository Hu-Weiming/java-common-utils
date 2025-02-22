package com.huweiming.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class NumberUtilsTest {

    @Test
    public void testToInt() {
        assertEquals(42, NumberUtils.toInt("42", 0));
        assertEquals(0, NumberUtils.toInt("abc", 0));
        assertEquals(-1, NumberUtils.toInt(null, -1));
    }

    @Test
    public void testToLong() {
        assertEquals(100L, NumberUtils.toLong("100", 0L));
        assertEquals(0L, NumberUtils.toLong("xyz", 0L));
    }

    @Test
    public void testToDouble() {
        assertEquals(3.14, NumberUtils.toDouble("3.14", 0.0), 0.001);
        assertEquals(0.0, NumberUtils.toDouble("bad", 0.0), 0.001);
    }

    @Test
    public void testIsNumeric() {
        assertTrue(NumberUtils.isNumeric("12345"));
        assertFalse(NumberUtils.isNumeric("12.34"));
        assertFalse(NumberUtils.isNumeric("abc"));
        assertFalse(NumberUtils.isNumeric(""));
        assertFalse(NumberUtils.isNumeric(null));
    }

    @Test
    public void testIsParsable() {
        assertTrue(NumberUtils.isParsable("3.14"));
        assertTrue(NumberUtils.isParsable("42"));
        assertFalse(NumberUtils.isParsable("abc"));
        assertFalse(NumberUtils.isParsable(null));
    }
}
