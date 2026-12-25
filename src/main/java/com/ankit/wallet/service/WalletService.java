package com.ankit.wallet.service;

import com.ankit.wallet.dto.transaction.SendRequest;
import com.ankit.wallet.dto.transaction.SendResponse;
import com.ankit.wallet.dto.transaction.WalletResponse;
import com.ankit.wallet.dto.wallte.TopUpRequest;
import com.ankit.wallet.dto.wallte.TopUpResponse;

import java.util.List;

public interface WalletService {
    SendResponse send(SendRequest request);

    TopUpResponse addBalance(TopUpRequest request);

    WalletResponse getWalletById(Long id);

    WalletResponse getCurrentBalance(Long id);

    List<WalletResponse> getAllWallets();
}
