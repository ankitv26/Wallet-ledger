package com.ankit.wallet.dto;

public record LoginRequest(
        String email,
        String password
) {
}
