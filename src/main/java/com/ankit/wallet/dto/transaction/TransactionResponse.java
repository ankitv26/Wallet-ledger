package com.ankit.wallet.dto.transaction;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TransactionResponse(
         Long id,
         Long senderId,
         Long receiverId,
         long amount,
         LocalDateTime createdAt
) {
}
