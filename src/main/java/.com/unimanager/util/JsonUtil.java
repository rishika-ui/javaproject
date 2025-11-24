package com.unimanager.util;

import java.util.Map;
import java.util.logging.Logger;

public class JsonUtil {
    private static final Logger logger = LoggerUtil.getLogger(JsonUtil.class);

    // Simple JSON conversion utility (in real project, use Jackson/Gson)
    public static String toJson(Map<String, Object> data) {
        if (data == null || data.isEmpty()) {
            return "{}";
        }

        StringBuilder json = new StringBuilder();
        json.append("{");

        boolean first = true;
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            if (!first) {
                json.append(",");
            }
            json.append("\"").append(entry.getKey()).append("\":");
            appendValue(json, entry.getValue());
            first = false;
        }

        json.append("}");
        return json.toString();
    }

    private static void appendValue(StringBuilder json, Object value) {
        if (value == null) {
            json.append("null");
        } else if (value instanceof String) {
            json.append("\"").append(escapeJsonString((String) value)).append("\"");
        } else if (value instanceof Number || value instanceof Boolean) {
            json.append(value);
        } else if (value instanceof Map) {
            json.append(toJson((Map<String, Object>) value));
        } else {
            json.append("\"").append(escapeJsonString(value.toString())).append("\"");
        }
    }

    private static String escapeJsonString(String str) {
        return str.replace("\\", "\\\\")
                 .replace("\"", "\\\"")
                 .replace("\b", "\\b")
                 .replace("\f", "\\f")
                 .replace("\n", "\\n")
                 .replace("\r", "\\r")
                 .replace("\t", "\\t");
    }

    public static void prettyPrintJson(Map<String, Object> data) {
        String json = toJson(data);
        logger.info("📄 JSON Output:\n" + formatJson(json));
    }

    private static String formatJson(String json) {
        // Simple formatting - in real project use proper JSON formatter
        return json.replace(",", ",\n ")
                  .replace("{", "{\n ")
                  .replace("}", "\n}");
    }
}