package com.ai.framework.util;

public final class NumberUtil {

    private NumberUtil() {}

    public static boolean isPositive(Integer value) {
        return value != null && value > 0;
    }

    public static Long toLong(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long) value;
        }
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        try {
            return Long.parseLong(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
