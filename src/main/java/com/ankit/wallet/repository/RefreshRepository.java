package com.ankit.wallet.repository;

import com.ankit.wallet.entity.AppUser;
import com.ankit.wallet.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByRefreshToken(String token);

//    List<RefreshToken> user(AppUser user);

    Optional<RefreshToken> findByUser(AppUser user);
}
