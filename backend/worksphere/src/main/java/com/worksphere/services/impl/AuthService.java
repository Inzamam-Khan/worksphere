package com.worksphere.services.impl;

import com.worksphere.dto.AuthResponse;
import com.worksphere.dto.LoginUserRequest;
import com.worksphere.dto.CreateUserRequest;
import com.worksphere.entity.User;
import com.worksphere.repository.UserRepository;
import com.worksphere.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException(
                "Email is already registered"
            );
        }

        User user = new User();

        user.setName(request.name());
        user.setEmail(request.email());

        user.setPassword(
            passwordEncoder.encode(request.password())
        );

        // Public registration cannot choose an elevated role.
        user.setRole("EMPLOYEE");

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(
            savedUser.getEmail(),
            savedUser.getRole()
        );

        return new AuthResponse(
            token,
            "Bearer",
            savedUser.getEmail(),
            savedUser.getRole()
        );
    }

    public AuthResponse login(LoginUserRequest request) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.email(),
                request.password()
            )
        );

        User user = userRepository.findByEmail(request.email())
                .orElseThrow();

        String token = jwtService.generateToken(
            user.getEmail(),
            user.getRole()
        );

        return new AuthResponse(
            token,
            "Bearer",
            user.getEmail(),
            user.getRole()
        );
    }
}