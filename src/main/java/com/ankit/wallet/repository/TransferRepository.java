package com.ankit.wallet.repository;

import com.ankit.wallet.entity.Transfer;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> id(Long id);
    @Query("select t from Transfer  t where t.senderId = :userId OR t.receiverId = :userId")
    List<Transfer> findByReceiverIdOrSenderId(@Param("userId") Long userId);
}
