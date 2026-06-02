package btvn.ex5.controller;

import btvn.ex5.dto.AuthRequest;
import btvn.ex5.dto.AuthResponse;
import btvn.ex5.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UserService userService,
            PasswordEncoder passwordEncoder) {

        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody AuthRequest request) {

        if (userService.exists(request.getUsername())) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponse(
                            "Username already exists"));
        }

        String encodedPassword =
                passwordEncoder.encode(
                        request.getPassword());

        userService.save(
                request.getUsername(),
                encodedPassword);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponse(
                        "Register successful"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody AuthRequest request) {

        String encodedPassword =
                userService.getPassword(
                        request.getUsername());

        if (encodedPassword == null) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(
                            "Invalid username or password"));
        }

        boolean matched =
                passwordEncoder.matches(
                        request.getPassword(),
                        encodedPassword);

        if (!matched) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse(
                            "Invalid username or password"));
        }

        return ResponseEntity.ok(
                new AuthResponse(
                        "Login successful"));
    }
}