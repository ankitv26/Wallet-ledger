package com.ankit.wallet.dto;

import lombok.Builder;

@Builder
public record WalletResponse(
        Long id,
        Long balance,
        UserProfileResponse user
) {
}
