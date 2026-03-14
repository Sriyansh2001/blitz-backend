package com.wings.utils;

public class ValidationUtil {

    public static void requireNotNullOrEmpty(String value, String errorMessage) {

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }

    }
}