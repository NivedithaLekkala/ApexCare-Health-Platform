package com.apexcare.auth;

import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(
            UserRepository repo,
            PasswordEncoder encoder,
            JwtService jwt) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public User register(@RequestBody User u) {

        u.setPassword(encoder.encode(u.getPassword()));

        if (u.getRole() == null) {
            u.setRole("USER");
        }

        return repo.save(u);
    }

    @PostMapping("/login")
    public Object login(@RequestBody User input) {

        User u = repo.findByUsername(input.getUsername())
                .orElseThrow();

        if (!encoder.matches(input.getPassword(), u.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return Map.of(
                "token",
                jwt.generate(u.getUsername(), u.getRole())
        );
    }
}