package com.huweiming.utils;

import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class CollectionUtilsTest {

    @Test
    public void testIsEmpty() {
        assertTrue(CollectionUtils.isEmpty((Collection<?>) null));
        assertTrue(CollectionUtils.isEmpty(new ArrayList<>()));
        assertFalse(CollectionUtils.isEmpty(Arrays.asList("a")));
    }

    @Test
    public void testIsNotEmpty() {
        assertFalse(CollectionUtils.isNotEmpty(null));
        assertTrue(CollectionUtils.isNotEmpty(Arrays.asList("a", "b")));
    }

    @Test
    public void testSafeList() {
        assertNotNull(CollectionUtils.safe((List<?>) null));
        assertEquals(0, CollectionUtils.safe((List<?>) null).size());
    }

    @Test
    public void testFirstOrNull() {
        assertNull(CollectionUtils.firstOrNull(null));
        assertNull(CollectionUtils.firstOrNull(new ArrayList<>()));
        assertEquals("first", CollectionUtils.firstOrNull(Arrays.asList("first", "second")));
    }

    @Test
    public void testPartition() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        List<List<Integer>> partitions = CollectionUtils.partition(list, 2);
        assertEquals(3, partitions.size());
        assertEquals(Arrays.asList(1, 2), partitions.get(0));
        assertEquals(Arrays.asList(3, 4), partitions.get(1));
        assertEquals(Arrays.asList(5), partitions.get(2));
    }
}
