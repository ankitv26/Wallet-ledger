package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.RefreshRequest;
import com.ankit.wallet.dto.RefreshResponse;
import com.ankit.wallet.entity.AppUser;
import com.ankit.wallet.entity.RefreshToken;
import com.ankit.wallet.jwt.JwtUtil;
import com.ankit.wallet.repository.AuthRepository;
import com.ankit.wallet.repository.RefreshRepository;
import com.ankit.wallet.service.RefreshService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshServiceImpl implements RefreshService {

    private final RefreshRepository refreshRepository;
    private final JwtUtil jwtUtil;
    private final AuthRepository authRepository;

    @Override
    @Transactional
    public RefreshToken generateRefreshToken(String email) {
        AppUser user = authRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found by email"));

        RefreshToken refreshToken = refreshRepository.findByUser(user)
                .orElseGet(() -> RefreshToken
                        .builder()
                        .user(user)
                        .build());
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        refreshToken.setExp(Instant.now().plus(Duration.ofDays(7)));

        return refreshRepository.save(refreshToken);
    }

    @Override
    public RefreshToken findByToken(String token) {
        return refreshRepository.findByRefreshToken(token)
                .orElseThrow(() -> new RuntimeException("token is invalid"));
    }

    @Override
    public boolean validateRefreshToken(String token) {
        RefreshToken refresh = findByToken(token);
        if (refresh.getExp().isBefore(Instant.now())) {
            refreshRepository.delete(refresh);
            throw new RuntimeException("token is Expired");
        }
        return true;
    }


    @Override
    @Transactional
    public RefreshResponse refresh(RefreshRequest request) {

        RefreshToken existing = findByToken(request.refreshToken());
        if (existing.getExp().isBefore(Instant.now())) {
            refreshRepository.delete(existing);
            throw new RuntimeException("token expire");
        }

        AppUser user = existing.getUser();
        if (user == null) {
            throw new IllegalStateException("refresh token is not linked to a user");
        }

        String accessToken = jwtUtil.generateToken(user);
        existing.setRefreshToken(UUID.randomUUID().toString());
        existing.setExp(Instant.now().plus(Duration.ofDays(7)));
        RefreshToken newRefreshToken = refreshRepository.save(existing);
        return RefreshResponse
                .builder()
                .message("Refresh Success")
                .accessToken(accessToken)
                .refreshToken(newRefreshToken.getRefreshToken())
                .build();
    }
}
