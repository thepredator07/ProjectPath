package com.projectPath.auth;

import com.projectPath.dto.UserRegisterRequest;
import com.projectPath.dto.UserLoginRequest;
import com.projectPath.dto.AuthLoginResponse;
import com.projectPath.dto.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor  // Lombok generates constructor for final fields
public class AuthController {

    private final AuthService authService;  // Injected service
    private final JWTUtils jwtUtils;        // Injected JWT utility

    // ---------------- Register a new user ----------------
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserRegisterRequest request) {
        authService.register(request); // call service
        return ResponseEntity.ok("User registered successfully");
    }

    // ---------------- Login user ----------------
    @PostMapping("/login")
    public ResponseEntity<AuthLoginResponse> login(@Valid @RequestBody UserLoginRequest request) {
        AuthLoginResponse response = authService.login(request); // returns token
        return ResponseEntity.ok(response);
    }

    // ---------------- Get logged-in user profile ----------------
    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> me(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(401).build(); // unauthorized
        }

        String token = authHeader.substring(7); // remove "Bearer "
        if (!jwtUtils.validateJwtToken(token)) {
            return ResponseEntity.status(401).build(); // invalid token
        }

        String email = jwtUtils.getEmailFromJwtToken(token);
        UserProfileResponse profile = authService.getProfile(email);
        return ResponseEntity.ok(profile);
    }
}
