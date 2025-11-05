package com.johisa.api.controller;

import static com.johisa.api.controller.dto.AuthDtos.*;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.johisa.api.model.Role;
import com.johisa.api.model.User;
import com.johisa.api.repo.UserRepository;
import com.johisa.api.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(UserRepository users, PasswordEncoder encoder, AuthenticationManager authManager, JwtService jwtService) {
        this.users = users; this.encoder = encoder; this.authManager = authManager; this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Validated @RequestBody RegisterRequest req) {
        if (users.existsByUsername(req.username) || users.existsByEmail(req.email)) {
            return ResponseEntity.badRequest().body("Usuario o email ya existen");
        }
        User u = new User();
        u.setUsername(req.username);
        u.setEmail(req.email);
        u.setFullName(req.fullName);
        u.setPasswordHash(encoder.encode(req.password));
        Role role = Role.valueOf(req.role.toUpperCase());
        u.setRole(role);
        users.save(u);
        String token = jwtService.generateToken(u);
        return ResponseEntity.ok(new AuthResponse(token, role.name(), u.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Validated @RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username, req.password));
        User u = (User) auth.getPrincipal();
        String token = jwtService.generateToken(u);
        return ResponseEntity.ok(new AuthResponse(token, u.getRole().name(), u.getUsername()));
    }
}
