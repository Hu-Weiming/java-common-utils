package com.huweiming.utils;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Lightweight JSON utility helpers (no external dependency).
 * For production use, prefer Jackson or Gson.
 */
public final class JsonUtils {

    private JsonUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Escapes special characters in a JSON string value.
     */
    public static String escapeString(String value) {
        if (value == null) return "null";
        StringBuilder sb = new StringBuilder();
        for (char c : value.toCharArray()) {
            switch (c) {
                case '"':  sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }

    /**
     * Creates a simple JSON key-value pair string.
     */
    public static String toJsonString(String key, Object value) {
        String v = value instanceof String
                ? "\"" + escapeString((String) value) + "\""
                : String.valueOf(value);
        return "{\"" + escapeString(key) + "\":" + v + "}";
    }

    /**
     * Builds a simple JSON object from a map of string keys to values.
     */
    public static String mapToJson(Map<String, Object> map) {
        if (map == null || map.isEmpty()) return "{}";
        StringBuilder sb = new StringBuilder("{");
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> entry = it.next();
            sb.append("\"").append(escapeString(entry.getKey())).append("\":");
            Object val = entry.getValue();
            if (val instanceof String) {
                sb.append("\"").append(escapeString((String) val)).append("\"");
            } else {
                sb.append(val);
            }
            if (it.hasNext()) sb.append(",");
        }
        sb.append("}");
        return sb.toString();
    }
}
