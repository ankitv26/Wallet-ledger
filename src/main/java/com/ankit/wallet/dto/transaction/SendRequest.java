package com.ankit.wallet.dto.transaction;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SendRequest(
        @NotNull(message = "receiverId is required")
        Long receiverId,
        @NotNull(message = "amount is required")
        @Positive(message = "amount must be positive")
        long amount
) {
}
