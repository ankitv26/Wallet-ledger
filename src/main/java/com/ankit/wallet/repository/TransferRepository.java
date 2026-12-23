package com.ankit.wallet.repository;

import com.ankit.wallet.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> id(Long id);
}
