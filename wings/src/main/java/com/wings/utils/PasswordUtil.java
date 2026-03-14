package com.wings.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Hash password
    public static String hashPassword(String password) {

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        return encoder.encode(password);
    }

    // Verify password
    public static boolean verifyPassword(String rawPassword, String hashedPassword) {

        if (rawPassword == null || hashedPassword == null) {
            return false;
        }

        return encoder.matches(rawPassword, hashedPassword);
    }
}