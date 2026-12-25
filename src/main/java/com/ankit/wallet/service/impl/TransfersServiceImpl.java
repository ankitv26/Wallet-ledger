package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.transaction.TransactionResponse;
import com.ankit.wallet.entity.Transfer;
import com.ankit.wallet.entity.User;
import com.ankit.wallet.repository.TransferRepository;
import com.ankit.wallet.repository.UserRepository;
import com.ankit.wallet.service.TransfersService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransfersServiceImpl implements TransfersService {

    private final TransferRepository repository;
    private final UserRepository userRepository;

    @Override
    public List<TransactionResponse> transactions() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
        return repository.findByReceiverIdOrSenderId(user.getId())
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
