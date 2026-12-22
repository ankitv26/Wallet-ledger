package com.ankit.wallet.dto;

import lombok.Builder;

import java.io.Serializable;

@Builder
public record LoginResponse(
        String message,
        String accessToken,
        String refreshToken
) implements Serializable {
}
