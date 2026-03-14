package com.wings.service;

import com.wings.exception.UserAlreadyExistsException;
import com.wings.model.User;
import com.wings.repository.UserRepository;
import com.wings.utils.PasswordUtil;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register user
    public String register(User user) {

        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser.isPresent()) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        userRepository.save(user);

        return "User registered successfully";
    }

    // Login
    public String login(String username, String password) {

        Optional<User> user = userRepository.findByUsername(username);

        if (user.isEmpty()) {
            throw new RuntimeException("Invalid Credentials");
        }

        if (!PasswordUtil.verifyPassword(password, user.get().getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }

        return "Login successful";
    }

    // Forgot password
    public String forgotPassword(String username, String newPassword) {

        Optional<User> user = userRepository.findByUsername(username);

        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User existingUser = user.get();
        existingUser.setPassword(newPassword);

        userRepository.save(existingUser);

        return "Password updated successfully";
    }

    // For testing
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}