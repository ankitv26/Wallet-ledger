package com.ankit.wallet.dto;

import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;


@Builder
public record UserResponse (
        Long id,
        String fName,
        String lName,
        long phone,
        String email,
        String role
//        WalletResponse wallet
) implements Serializable {

}