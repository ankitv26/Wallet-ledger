package com.ankit.wallet.dto.transaction;

import com.ankit.wallet.dto.auth.UserProfileResponse;
import lombok.Builder;

@Builder
public record WalletResponse(
        Long id,
        Long balance,
        UserProfileResponse user
) {
}
