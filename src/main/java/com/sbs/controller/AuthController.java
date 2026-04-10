package com.sbs.controller;

import com.sbs.dto.request.LoginRequest;
import com.sbs.dto.response.AuthResponse;
import com.sbs.entity.User;
import com.sbs.repository.UserRepository;
import com.sbs.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        // 🔐 1. Authenticate user (email + password)
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
        );

        // 🔍 2. Fetch user from DB
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        // 🎟️ 3. Generate JWT token
        String token = jwtUtil.generateToken(user);

        // 📦 4. Return response
        return new AuthResponse(token, user.getEmail(), user.getRole());
    }

}
