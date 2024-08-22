package com.huweiming.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class MathUtilsTest {

    @Test
    public void testClampInt() {
        assertEquals(5, MathUtils.clamp(5, 0, 10));
        assertEquals(0, MathUtils.clamp(-1, 0, 10));
        assertEquals(10, MathUtils.clamp(15, 0, 10));
    }

    @Test
    public void testRound() {
        assertEquals(3.14, MathUtils.round(3.14159, 2), 0.001);
        assertEquals(3.1, MathUtils.round(3.14159, 1), 0.001);
    }

    @Test
    public void testIsEvenOdd() {
        assertTrue(MathUtils.isEven(4));
        assertFalse(MathUtils.isEven(3));
        assertTrue(MathUtils.isOdd(7));
        assertFalse(MathUtils.isOdd(8));
    }

    @Test
    public void testFactorial() {
        assertEquals(1, MathUtils.factorial(0));
        assertEquals(1, MathUtils.factorial(1));
        assertEquals(120, MathUtils.factorial(5));
        assertEquals(720, MathUtils.factorial(6));
    }

    @Test
    public void testGcd() {
        assertEquals(6, MathUtils.gcd(12, 18));
        assertEquals(1, MathUtils.gcd(7, 13));
        assertEquals(5, MathUtils.gcd(15, 25));
    }
}
