package com.ankit.wallet.service;

import com.ankit.wallet.dto.*;

import java.util.List;

public interface WalletService {
    SendResponse send(SendRequest request);

    AddBalanceResponse addBalance(AddBalanceRequest request);

    WalletResponse getWalletById(Long id);

    WalletResponse getCurrentBalance(Long id);

    List<WalletResponse> getAllWallets();
}
