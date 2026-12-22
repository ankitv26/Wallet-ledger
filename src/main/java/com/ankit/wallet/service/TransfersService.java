package com.ankit.wallet.service;

import com.ankit.wallet.dto.TransactionResponse;

import java.util.List;

public interface TransfersService {
    List<TransactionResponse> transactions();

    TransactionResponse transactionsById(Long id);
}
