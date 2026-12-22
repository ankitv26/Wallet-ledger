package com.ankit.wallet.dto;

import java.io.Serializable;

public record SignupRequest(
        String fName,
        String lName,
        long phone,
        String email,
        String password
) implements Serializable {
}
