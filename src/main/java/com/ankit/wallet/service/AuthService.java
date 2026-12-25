package com.ankit.wallet.service;

import com.ankit.wallet.dto.auth.LoginRequest;
import com.ankit.wallet.dto.auth.LoginResponse;
import com.ankit.wallet.dto.auth.SignupRequest;
import com.ankit.wallet.dto.auth.SignupResponse;

public interface AuthService {
    SignupResponse signup(SignupRequest request);

    SignupResponse getUserById(Long id);

    LoginResponse login(LoginRequest request);

}
