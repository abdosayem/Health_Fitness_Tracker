
package com.fitness.backend.auth;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import com.fitness.backend.exception.InvalidCredentialsException;
import com.fitness.backend.exception.EmailAlreadyExistsException;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public AppUser register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.getPassword());

        AppUser user = new AppUser(
                request.getDisplayName(),
                request.getEmail(),
                hashedPassword);

        return userRepository.save(user);
    }

    public AppUser login(LoginRequest request) {

        AppUser user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException(
                        "Invalid email or password"));

        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash());

        if (!passwordMatches) {
            throw new InvalidCredentialsException(
                    "Invalid email or password");
        }

        return user;
    }

    public String getToken(String email) {
        return jwtService.generateToken(email);
    }
}
