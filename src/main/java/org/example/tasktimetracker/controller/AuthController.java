package org.example.tasktimetracker.controller;

import jakarta.validation.Valid;
import org.example.tasktimetracker.dto.AuthRequest;
import org.example.tasktimetracker.dto.AuthResponse;
import org.example.tasktimetracker.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Value("${app.auth.username}")
    private String expectedUsername;

    @Value("${app.auth.password}")
    private String expectedPassword;

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/token")
    public AuthResponse createToken(@Valid @RequestBody AuthRequest request) {
        if (!expectedUsername.equals(request.getUsername()) || !expectedPassword.equals(request.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
        return new AuthResponse(jwtService.generateToken(request.getUsername()));
    }
}
