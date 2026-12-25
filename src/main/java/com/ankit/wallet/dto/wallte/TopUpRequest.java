package com.ankit.wallet.dto.wallte;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TopUpRequest(
        @NotNull(message = "balance is required")
        @Positive(message = "balance must be positive")
        Long balance
) {
}
