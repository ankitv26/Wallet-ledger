package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.LoginRequest;
import com.ankit.wallet.dto.LoginResponse;
import com.ankit.wallet.dto.SignupRequest;
import com.ankit.wallet.dto.SignupResponse;
import com.ankit.wallet.entity.AppUser;
import com.ankit.wallet.entity.RefreshToken;
import com.ankit.wallet.jwt.JwtUtil;
import com.ankit.wallet.repository.AuthRepository;
import com.ankit.wallet.service.AuthService;
import com.ankit.wallet.service.RefreshService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final RefreshService refreshService;

    @CacheEvict(value = "auth")
    @Override
    public SignupResponse signup(SignupRequest request) {
        AppUser user = AppUser.builder()
                .fName(request.fName())
                .lName(request.lName())
                .phone(request.phone())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role("USER")
                .build();

        AppUser saved = repository.save(user);

        return SignupResponse.builder()
                .id(saved.getId())
                .fName(saved.getFName())
                .lName(saved.getLName())
                .phone(saved.getPhone())
                .email(saved.getEmail())
                .role(saved.getRole())
                .build();
    }

    @Override
    @Cacheable(value = "user")
    public SignupResponse getUserById(Long id) {
        AppUser saved = repository.findById(id).orElseThrow(() -> new UsernameNotFoundException("user not found"));
        return SignupResponse.builder()
                .id(saved.getId())
                .fName(saved.getFName())
                .lName(saved.getLName())
                .phone(saved.getPhone())
                .email(saved.getEmail())
                .role(saved.getRole())
                .build();
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));


        String accessToken = jwtUtil.generateToken((UserDetails) Objects.requireNonNull(authenticate.getPrincipal()));
        RefreshToken refresh = refreshService.generateRefreshToken(request.email());
        SecurityContextHolder.getContext().setAuthentication(authenticate);
        return LoginResponse
                .builder()
                .message("login Success")
                .accessToken(accessToken)
                .refreshToken(refresh.getRefreshToken())
                .build();
    }

}
