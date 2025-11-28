package com.example.product.controller.auth;

import com.example.product.dto.AuthRequestDTO;
import com.example.product.dto.AuthResponseDTO;
import com.example.product.model.User;
import com.example.product.repository.UserRepository;
import com.example.product.response.ApiResponse;
import com.example.product.utility.JwtUtils;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Authentication API (Signup & Login)")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @PostMapping("/signup")
    @Operation(
            summary = "Signup a new user",
            description = "Creates a new user account using username and password."
    )
    public ResponseEntity<ApiResponse<Void>> signup(@Valid @RequestBody AuthRequestDTO dto) {
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            ApiResponse<Void> response = new ApiResponse<>(false,
                    HttpStatus.BAD_REQUEST.value(),
                    "Username already exists",
                    null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(User.Role.USER)
                .build();

        userRepository.save(user);

        ApiResponse<Void> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "User registration successful",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(
            summary = "User login",
            description = "Validates user credentials and provides a JWT token if authentication succeeds."
    )
    public ResponseEntity<ApiResponse<AuthResponseDTO>> login(@Valid @RequestBody AuthRequestDTO dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
        );

        String token = jwtUtils.generateToken(dto.getUsername());
        Date expirationTime = jwtUtils.extractExpiration(token);

        AuthResponseDTO responseDTO = new AuthResponseDTO(token, expirationTime);

        ApiResponse<AuthResponseDTO> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Login successful",
                responseDTO
        );

        return ResponseEntity.ok(response);
    }
}
