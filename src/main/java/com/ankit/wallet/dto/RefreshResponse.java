package com.ankit.wallet.dto;

import lombok.Builder;

@Builder
public record RefreshResponse(
        String message,
        String accessToken,
        String refreshToken
) {
}
