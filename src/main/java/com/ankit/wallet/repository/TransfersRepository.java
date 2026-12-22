package com.ankit.wallet.repository;

import com.ankit.wallet.entity.Transfers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransfersRepository extends JpaRepository<Transfers, Long> {
    List<Transfers> id(Long id);
}
