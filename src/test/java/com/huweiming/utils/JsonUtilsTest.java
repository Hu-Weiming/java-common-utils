package com.huweiming.utils;

import com.google.gson.JsonParser;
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
    public void testEscapeEveryControlCharacter() {
        StringBuilder value = new StringBuilder();
        for (char c = 0; c < 0x20; c++) {
            value.append(c);
        }
        String escaped = JsonUtils.escapeString(value.toString());

        assertFalse(escaped.chars().anyMatch(c -> c < 0x20));
        assertEquals(value.toString(), JsonParser.parseString("\"" + escaped + "\"").getAsString());
        assertEquals("\\b\\f\\u0000\\u001f", JsonUtils.escapeString("\b\f" + (char) 0 + (char) 31));
    }

    @Test
    public void testControlCharactersInObjectKeysAndValues() {
        String key = "key" + (char) 1;
        String value = "value\b\f";
        Map<String, Object> map = new LinkedHashMap<>();
        map.put(key, value);

        for (String json : new String[]{JsonUtils.toJsonString(key, value), JsonUtils.mapToJson(map)}) {
            assertFalse(json.chars().anyMatch(c -> c < 0x20));
            assertEquals(value, JsonParser.parseString(json).getAsJsonObject().get(key).getAsString());
        }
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
