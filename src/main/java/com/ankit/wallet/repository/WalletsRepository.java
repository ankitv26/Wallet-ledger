package com.ankit.wallet.repository;

import com.ankit.wallet.entity.AppUser;
import com.ankit.wallet.entity.Wallets;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WalletsRepository extends JpaRepository<Wallets, Long> {
    Optional<Wallets> findByUser(AppUser user);

    List<Wallets> user(AppUser user);

    List<Wallets> id(Long id);
}
