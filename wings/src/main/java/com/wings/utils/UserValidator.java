package com.wings.utils;

public class UserValidator {

    public static String validateUsername(String username) {

        ValidationUtil.requireNotNullOrEmpty(username, "Username is required");

        username = username.trim();

        if (username.length() == 0) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (username.length() > 10) {
            throw new IllegalArgumentException("Username cannot exceed 10 characters");
        }

        if (!username.matches("^[A-Za-z]+$")) {
            throw new IllegalArgumentException("Username must contain only alphabets");
        }

        return username;
    }
}