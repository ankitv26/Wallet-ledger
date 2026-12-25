package com.ankit.wallet.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.io.Serializable;

public record SignupRequest(
        String fName,
        String lName,
        long phone,
        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        String email,
        @NotBlank(message = "password is required")
        String password
) implements Serializable {
}
