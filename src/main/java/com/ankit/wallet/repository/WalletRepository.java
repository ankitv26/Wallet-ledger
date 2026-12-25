package com.ankit.wallet.repository;

import com.ankit.wallet.entity.User;
import com.ankit.wallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user);

    List<Wallet> user(User user);

    List<Wallet> id(Long id);

    Optional<Wallet> findByIdAndUserId(Long id,Long userId);
}
