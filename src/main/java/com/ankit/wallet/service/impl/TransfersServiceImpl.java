package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.TransactionResponse;
import com.ankit.wallet.entity.Transfers;
import com.ankit.wallet.repository.TransfersRepository;
import com.ankit.wallet.service.TransfersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransfersServiceImpl implements TransfersService {

    private final TransfersRepository repository;

    @Override
    public List<TransactionResponse> transactions() {

        return repository.findAll()
                .stream()
                .map(transfer-> TransactionResponse
                        .builder()
                        .id(transfer.getId())
                        .senderId(transfer.getSenderId())
                        .receiverId(transfer.getReceiverId())
                        .amount(transfer.getAmount())
                        .createdAt(transfer.getCreatedAt())
                        .build()).toList();
    }

    @Override
    public TransactionResponse transactionsById(Long id) {

        Transfers transfers = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("transactions not found "));

        return TransactionResponse
                .builder()
                .id(transfers.getId())
                .senderId(transfers.getSenderId())
                .receiverId(transfers.getReceiverId())
                .amount(transfers.getAmount())
                .createdAt(transfers.getCreatedAt())
                .build();
    }
}
