package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.*;
import com.ankit.wallet.entity.AppUser;
import com.ankit.wallet.entity.Transfers;
import com.ankit.wallet.entity.Wallets;
import com.ankit.wallet.repository.AuthRepository;
import com.ankit.wallet.repository.TransfersRepository;
import com.ankit.wallet.repository.WalletsRepository;
import com.ankit.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletsRepository repository;
    private final AuthRepository authRepository;
    private final TransfersRepository transfersRepository;


    @Override
    @Transactional
    public SendResponse send(SendRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        AppUser user = authRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found "));
        Wallets sender = repository.findByUser(user).orElseThrow(
                () -> new UsernameNotFoundException("user not found"));
        Wallets receiver = repository.findById(request.receiverId()).orElseThrow(
                () -> new UsernameNotFoundException("user not found"));

        if (sender.getBalance() < request.amount()) {
            throw new RuntimeException("invalide balance nhi h");
        }
        sender.setBalance(sender.getBalance() - request.amount());
        receiver.setBalance(receiver.getBalance() + request.amount());


        Wallets senderNew = repository.save(sender);
        Wallets receiverNew = repository.save(receiver);

        Long senderId = senderNew.getId();
        Long receiverId = receiverNew.getId();

        Transfers transaction = Transfers.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .amount(request.amount())
                .build();
        transfersRepository.save(transaction);
        return new SendResponse("payment Success");
    }

    @Override
    @Transactional
    public AddBalanceResponse addBalance(AddBalanceRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        String email = authentication.getName();
        AppUser user = authRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));

        Wallets wallets = repository.findByUser(user).orElseGet(() -> Wallets.builder()
                .user(user)
                .balance(0L)
                .build());

        wallets.setBalance(wallets.getBalance() + request.balance());


        Wallets save = repository.save(wallets);

        return new AddBalanceResponse(save.getBalance());
    }

    @Override
    public WalletResponse getWalletById(Long id) {
        Wallets wallets = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("wallet not found "));
        AppUser user = wallets.getUser();
        UserResponse userResponse = UserResponse.builder()
                .id(user.getId())
                .fName(user.getFName())
                .lName(user.getLName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
        return WalletResponse.builder()
                .id(wallets.getId())
                .balance(wallets.getBalance())
                .user(userResponse)
                .build();
    }

    @Override
    public WalletResponse getCurrentBalance(Long id) {
        Wallets wallets = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("wallet not found "));
        AppUser user = wallets.getUser();
        UserResponse userResponse = UserResponse.builder()
                .id(user.getId())
                .fName(user.getFName())
                .lName(user.getLName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
        return WalletResponse.builder().id(wallets.getId()).balance(wallets.getBalance()).user(userResponse ).build();
    }

    @Override
    public List<WalletResponse> getAllWallets() {

        return  repository.findAll()
                .stream()
                .map(wallets -> {
                    UserResponse userResponse = UserResponse.builder()
                            .id(wallets.getUser().getId())
                            .fName(wallets.getUser().getFName())
                            .lName(wallets.getUser().getLName())
                            .email(wallets.getUser().getEmail())
                            .phone(wallets.getUser().getPhone())
                            .role(wallets.getUser().getRole())
                            .build();

                    return WalletResponse.builder()
                            .id(wallets.getId())
                            .balance(wallets.getBalance())
                            .user(userResponse)
                            .build();
                }).toList();
    }
}
