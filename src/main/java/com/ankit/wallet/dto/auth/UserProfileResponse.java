package com.ankit.wallet.dto.auth;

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
) implements Serializable {

}