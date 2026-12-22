package com.ankit.wallet.service;

import com.ankit.wallet.dto.LoginRequest;
import com.ankit.wallet.dto.LoginResponse;
import com.ankit.wallet.dto.SignupRequest;
import com.ankit.wallet.dto.SignupResponse;

public interface AuthService {
    SignupResponse signup(SignupRequest request);

    SignupResponse getUserById(Long id);

    LoginResponse login(LoginRequest request);

}
