package com.huweiming.utils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Fluent builder for creating Map instances.
 */
public class MapBuilder<K, V> {

    private final Map<K, V> map;

    private MapBuilder(Map<K, V> map) {
        this.map = map;
    }

    public static <K, V> MapBuilder<K, V> hashMap() {
        return new MapBuilder<>(new HashMap<>());
    }

    public static <K, V> MapBuilder<K, V> linkedHashMap() {
        return new MapBuilder<>(new LinkedHashMap<>());
    }

    public MapBuilder<K, V> put(K key, V value) {
        map.put(key, value);
        return this;
    }

    public MapBuilder<K, V> putAll(Map<K, V> other) {
        map.putAll(other);
        return this;
    }

    public Map<K, V> build() {
        return map;
    }

    public Map<K, V> buildUnmodifiable() {
        return java.util.Collections.unmodifiableMap(new HashMap<>(map));
    }
}
