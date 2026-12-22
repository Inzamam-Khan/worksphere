package com.worksphere.controllers;

import com.worksphere.dto.AuthResponse;
import com.worksphere.dto.LoginUserRequest;
import com.worksphere.dto.CreateUserRequest;
import com.worksphere.services.impl.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


        @GetMapping("/profile")
        public ResponseEntity<?> profile(Authentication authentication) {

        return ResponseEntity.ok(
        authentication.getName()
    );
}

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody CreateUserRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginUserRequest request) {

        return ResponseEntity.ok(
            authService.login(request)
        );
    }


}