package com.alex.googlekeep.authservice.controller;

import com.alex.googlekeep.authservice.dto.AuthResponse;
import com.alex.googlekeep.authservice.dto.CreateUserRequest;
import com.alex.googlekeep.authservice.dto.LoginUserRequest;
import com.alex.googlekeep.authservice.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody @Valid CreateUserRequest createUserRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.createUser(createUserRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginUserRequest loginUserRequest) {
        return ResponseEntity.ok(authService.loginUser(loginUserRequest));
    }

}
