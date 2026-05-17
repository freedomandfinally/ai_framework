package com.ai.framework.util;

public final class StringUtil {

    private StringUtil() {}

    public static boolean isBlank(CharSequence s) {
        return s == null || s.toString().trim().isEmpty();
    }

    public static boolean isNotBlank(CharSequence s) {
        return !isBlank(s);
    }

    public static String nullToEmpty(CharSequence s) {
        return s == null ? "" : s.toString();
    }
}
