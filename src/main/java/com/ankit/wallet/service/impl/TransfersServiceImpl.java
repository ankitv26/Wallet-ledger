package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.TransactionResponse;
import com.ankit.wallet.entity.Transfer;
import com.ankit.wallet.repository.TransferRepository;
import com.ankit.wallet.service.TransfersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransfersServiceImpl implements TransfersService {

    private final TransferRepository repository;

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

        Transfer transfer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("transactions not found "));

        return TransactionResponse
                .builder()
                .id(transfer.getId())
                .senderId(transfer.getSenderId())
                .receiverId(transfer.getReceiverId())
                .amount(transfer.getAmount())
                .createdAt(transfer.getCreatedAt())
                .build();
    }
}
