package com.ankit.wallet.service;

import com.ankit.wallet.dto.RefreshRequest;
import com.ankit.wallet.dto.RefreshResponse;
import com.ankit.wallet.entity.RefreshToken;

public interface RefreshService {
    RefreshToken generateRefreshToken(String email);

    RefreshToken findByToken(String token);

    boolean validateRefreshToken(String token);

    RefreshResponse refresh(RefreshRequest request);


}
