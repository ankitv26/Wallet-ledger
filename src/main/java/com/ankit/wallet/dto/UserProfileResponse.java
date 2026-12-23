package com.ankit.wallet.dto;

import lombok.Builder;

import java.io.Serializable;


@Builder
public record UserProfileResponse(
        Long id,
        String fName,
        String lName,
        long phone,
        String email,
        String role
//        WalletResponse wallet
) implements Serializable {

}