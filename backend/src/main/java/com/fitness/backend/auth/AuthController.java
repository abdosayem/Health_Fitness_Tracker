
package com.fitness.backend.auth;

import com.fitness.backend.user.AppUser;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(
            @Valid @RequestBody RegisterRequest request) {

        AppUser user = authService.register(request);

        Map<String, Object> response = Map.of(
                "id", user.getId(),
                "displayName", user.getDisplayName(),
                "email", user.getEmail(),
                "message", "Registration successful");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

@PostMapping("/login")
public ResponseEntity<Map<String, Object>> login(
        @RequestBody LoginRequest request) {

    AppUser user = authService.login(request);

    String token = authService.getToken(user.getEmail());

    Map<String, Object> response = Map.of(
            "id", user.getId(),
            "displayName", user.getDisplayName(),
            "email", user.getEmail(),
            "token", token,
            "message", "Login successful");

    return ResponseEntity.ok(response);
}

}
