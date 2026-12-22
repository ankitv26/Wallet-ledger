package com.ankit.wallet.dto;

import com.ankit.wallet.entity.AppUser;
import lombok.Builder;
import org.springframework.security.core.userdetails.User;

@Builder
public record WalletResponse(
        Long id,
        Long balance,
        UserResponse user
) {
}
