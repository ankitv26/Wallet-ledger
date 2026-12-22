package com.ankit.wallet.dto;

public record SendRequest(
        Long receiverId,
        long amount
) {
}
