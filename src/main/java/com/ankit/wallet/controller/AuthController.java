package com.ankit.wallet.controller;

import com.ankit.wallet.dto.auth.LoginRequest;
import com.ankit.wallet.dto.auth.LoginResponse;
import com.ankit.wallet.dto.auth.RefreshRequest;
import com.ankit.wallet.dto.auth.RefreshResponse;
import com.ankit.wallet.dto.auth.SignupRequest;
import com.ankit.wallet.dto.auth.SignupResponse;
import com.ankit.wallet.service.AuthService;
import com.ankit.wallet.service.RefreshService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;
    private final RefreshService refreshService;


    @PostMapping("/register")
    public ResponseEntity<SignupResponse> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(service.login(request));

    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        return ResponseEntity.ok(refreshService.refresh(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SignupResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUserById(id));
    }

}
