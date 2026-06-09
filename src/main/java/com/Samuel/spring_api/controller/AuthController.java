package com.Samuel.spring_api.controller;

import com.Samuel.spring_api.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    // ⚠️ In-memory storage — replace with DB in production
    private final Map<String, String> users = new ConcurrentHashMap<>();

    public AuthController(JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = passwordEncoder.encode(body.get("password"));
        users.put(username, password);
        return Map.of("message", "User registered");
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String stored = users.get(username);

        if (stored == null || !passwordEncoder.matches(password, stored)) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(username);
        return Map.of("token", token);
    }
}