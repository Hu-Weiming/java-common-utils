package com.huweiming.utils;

import org.junit.Test;
import java.util.LinkedHashMap;
import java.util.Map;
import static org.junit.Assert.*;

public class JsonUtilsTest {

    @Test
    public void testEscapeString() {
        assertEquals("hello", JsonUtils.escapeString("hello"));
        assertEquals("he said \\\"hi\\\"", JsonUtils.escapeString("he said \"hi\""));
        assertEquals("line1\\nline2", JsonUtils.escapeString("line1\nline2"));
        assertEquals("null", JsonUtils.escapeString(null));
    }

    @Test
    public void testToJsonString() {
        assertEquals("{\"name\":\"Alice\"}", JsonUtils.toJsonString("name", "Alice"));
        assertEquals("{\"age\":30}", JsonUtils.toJsonString("age", 30));
        assertEquals("{\"active\":true}", JsonUtils.toJsonString("active", true));
    }

    @Test
    public void testMapToJson() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("name", "Bob");
        map.put("age", 25);
        String json = JsonUtils.mapToJson(map);
        assertEquals("{\"name\":\"Bob\",\"age\":25}", json);
    }

    @Test
    public void testMapToJsonEmpty() {
        assertEquals("{}", JsonUtils.mapToJson(null));
        assertEquals("{}", JsonUtils.mapToJson(new LinkedHashMap<>()));
    }
}
