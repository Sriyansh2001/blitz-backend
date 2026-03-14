package com.wings.controller;

import com.wings.dto.LoginResponse;
import com.wings.dto.LoginRequest;
import com.wings.dto.RegisterRequest;
import com.wings.model.User;
import com.wings.service.AuthService;
import com.wings.utils.PasswordUtil;
import com.wings.utils.ValidationUtil;
import com.wings.security.JwtUtil;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {

        String username = request.getUsername();
        String password = request.getPassword();

        User user = new User(
                username,
                PasswordUtil.hashPassword(password),
                request.getEmail()
        );

        authService.register(user);

        return "User registered successfully";
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        String user = authService.login(
                request.getUsername(),
                request.getPassword()
        );

        String token = jwtUtil.generateToken(user);

        return new LoginResponse(token);
    }
}