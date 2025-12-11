package io.github.amanullah.hospitalsystem.controller;
import io.github.amanullah.hospitalsystem.dto.AuthRequest;
import io.github.amanullah.hospitalsystem.dto.RegisterRequest;


import io.github.amanullah.hospitalsystem.security.*;
import io.github.amanullah.hospitalsystem.repository.UserRepository;
import io.github.amanullah.hospitalsystem.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Set;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UserRepository repo, PasswordEncoder encoder) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = repo;
        this.passwordEncoder = encoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
            // load user roles
            User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
            List<String> roles = user.getRoles().stream().collect(Collectors.toList());
            String token = jwtUtil.generateToken(user.getUsername(), roles);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }
    }

    // Optional: register endpoint (hash password)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest r) {
        if (userRepository.findByUsername(r.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username exists"));
        }
        User u = new User();
        u.setUsername(r.getUsername());
        u.setPassword(passwordEncoder.encode(r.getPassword()));
        u.setRoles(Set.copyOf(r.getRoles()));
        userRepository.save(u);
        return ResponseEntity.ok(Map.of("msg", "user created"));
    }
}
