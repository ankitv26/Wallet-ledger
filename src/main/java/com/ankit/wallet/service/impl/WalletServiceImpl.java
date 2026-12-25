package com.ankit.wallet.service.impl;

import com.ankit.wallet.dto.transaction.SendRequest;
import com.ankit.wallet.dto.transaction.SendResponse;
import com.ankit.wallet.dto.auth.UserProfileResponse;
import com.ankit.wallet.dto.transaction.WalletResponse;
import com.ankit.wallet.dto.wallte.TopUpRequest;
import com.ankit.wallet.dto.wallte.TopUpResponse;
import com.ankit.wallet.entity.Transfer;
import com.ankit.wallet.entity.User;
import com.ankit.wallet.entity.Wallet;
import com.ankit.wallet.repository.TransferRepository;
import com.ankit.wallet.repository.UserRepository;
import com.ankit.wallet.repository.WalletRepository;
import com.ankit.wallet.service.WalletService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository repository;
    private final UserRepository userRepository;
    private final TransferRepository transferRepository;


    @Override
    @Transactional
    public SendResponse send(SendRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found "));
        Wallet sender = repository.findByUser(user).orElseThrow(
                () -> new UsernameNotFoundException("user not found"));
        Wallet receiver = repository.findById(request.receiverId()).orElseThrow(
                () -> new UsernameNotFoundException("user not found"));

        if (sender.getId().equals(receiver.getId()))
            throw new RuntimeException("self transfer is not allow");
        if (sender.getBalance() < request.amount())
            throw new RuntimeException("invalid balance nhi h");

        sender.setBalance(sender.getBalance() - request.amount());
        receiver.setBalance(receiver.getBalance() + request.amount());


        Wallet senderNew = repository.save(sender);
        Wallet receiverNew = repository.save(receiver);

        Long senderId = senderNew.getId();
        Long receiverId = receiverNew.getId();

        Transfer transaction = Transfer.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .amount(request.amount())
                .build();
        transferRepository.save(transaction);
        return new SendResponse("payment Success");
    }

    @Override
    @Transactional
    public TopUpResponse addBalance(TopUpRequest request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));

        Wallet wallet = repository.findByUser(user).orElseGet(() -> Wallet.builder()
                .user(user)
                .balance(0L)
                .build());

        wallet.setBalance(wallet.getBalance() + request.balance());


        Wallet save = repository.save(wallet);

        return new TopUpResponse(save.getBalance());
    }

    @Override
    public WalletResponse getWalletById(Long id) {
        Authentication authentication = SecurityContextHolder
                .getContext().getAuthentication();

        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() ->
                new RuntimeException("User not found"));


        Wallet wallet = repository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new EntityNotFoundException("wallet not found"));

        UserProfileResponse userProfileResponse = UserProfileResponse.builder()
                .id(user.getId())
                .fName(user.getFName())
                .lName(user.getLName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
        return WalletResponse.builder()
                .id(wallet.getId())
                .balance(wallet.getBalance())
                .user(userProfileResponse)
                .build();
    }

    @Override
    public WalletResponse getCurrentBalance(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("user not found"));
        Wallet wallet = repository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new EntityNotFoundException("wallet not found "));
        UserProfileResponse userProfileResponse = UserProfileResponse.builder()
                .id(user.getId())
                .fName(user.getFName())
                .lName(user.getLName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
        return WalletResponse.builder()
                .id(wallet.getId())
                .balance(wallet.getBalance())
                .user(userProfileResponse)
                .build();
    }

    @Override
    public List<WalletResponse> getAllWallets() {

        return repository.findAll()
                .stream()
                .map(wallet -> {
                    UserProfileResponse userProfileResponse = UserProfileResponse.builder()
                            .id(wallet.getUser().getId())
                            .fName(wallet.getUser().getFName())
                            .lName(wallet.getUser().getLName())
                            .email(wallet.getUser().getEmail())
                            .phone(wallet.getUser().getPhone())
                            .role(wallet.getUser().getRole())
                            .build();

                    return WalletResponse.builder()
                            .id(wallet.getId())
                            .balance(wallet.getBalance())
                            .user(userProfileResponse)
                            .build();
                }).toList();
    }
}
