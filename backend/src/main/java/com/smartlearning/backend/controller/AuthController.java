package com.smartlearning.backend.controller;

import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.smartlearning.backend.util.JwtUtil;
import com.smartlearning.backend.dto.AuthResponse;
import com.smartlearning.backend.dto.LoginRequest;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @GetMapping("/test")
    public String testApi() {
        return "Auth Controller is Working!";
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        return userService.login(request);

    }

    @GetMapping("/token")
    public String generateToken() {

        return jwtUtil.generateToken("om3@gmail.com");

    }

    @GetMapping("/profile")
    public String profile() {
        return "Welcome! You have accessed a protected API.";
    }
}