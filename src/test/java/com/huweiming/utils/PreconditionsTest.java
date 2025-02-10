package com.huweiming.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class PreconditionsTest {

    @Test
    public void testCheckNotNull() {
        assertEquals("hello", Preconditions.checkNotNull("hello", "msg"));
    }

    @Test(expected = NullPointerException.class)
    public void testCheckNotNullThrows() {
        Preconditions.checkNotNull(null, "was null");
    }

    @Test
    public void testCheckArgument() {
        Preconditions.checkArgument(true, "ok");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCheckArgumentThrows() {
        Preconditions.checkArgument(false, "bad arg");
    }

    @Test(expected = IllegalStateException.class)
    public void testCheckStateThrows() {
        Preconditions.checkState(false, "bad state");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCheckNotEmptyThrows() {
        Preconditions.checkNotEmpty("", "empty string");
    }

    @Test
    public void testCheckNotEmpty() {
        Preconditions.checkNotEmpty("value", "msg");
    }
}
