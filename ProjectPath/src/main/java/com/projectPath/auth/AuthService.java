package com.projectPath.auth;

import com.projectPath.dto.UserRegisterRequest;
import com.projectPath.dto.UserLoginRequest;
import com.projectPath.dto.AuthLoginResponse;
import com.projectPath.dto.UserProfileResponse;
import com.projectPath.user.User;
import com.projectPath.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final  UserRepository userRepository;
    private final  PasswordEncoder passwordEncoder;
    private final  JWTUtils jwtUtils;

    public void register(UserRegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
    }

    public AuthLoginResponse login(UserLoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtils.generateJwtToken(user);
        return new AuthLoginResponse(token);
    }

    public UserProfileResponse getProfile(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        return new UserProfileResponse(user.getId(), user.getName(), user.getEmail(),
                user.getRole(), user.getExperienceYears());
    }
}
