package com.ankit.wallet.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter @Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transfers")
public class Transfers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long senderId;
    private Long receiverId;
    private long amount;
    @CreationTimestamp
    @JsonFormat(pattern = "dd-MM-yyyy hh:mm:ss a")
    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt;
}
