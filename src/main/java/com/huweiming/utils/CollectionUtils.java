package com.huweiming.utils;

import java.util.*;

/**
 * Utility class for collection operations.
 */
public final class CollectionUtils {

    private CollectionUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isNotEmpty(Collection<?> collection) {
        return !isEmpty(collection);
    }

    public static boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static <T> List<T> safe(List<T> list) {
        return list == null ? Collections.emptyList() : list;
    }

    public static <T> Set<T> safe(Set<T> set) {
        return set == null ? Collections.emptySet() : set;
    }

    public static <T> T firstOrNull(List<T> list) {
        return isEmpty(list) ? null : list.get(0);
    }

    public static <T> List<List<T>> partition(List<T> list, int size) {
        if (list == null || size <= 0) {
            throw new IllegalArgumentException("List must not be null and size must be positive");
        }
        List<List<T>> partitions = new ArrayList<>();
        for (int i = 0; i < list.size(); i += size) {
            partitions.add(list.subList(i, Math.min(i + size, list.size())));
        }
        return partitions;
    }
}
