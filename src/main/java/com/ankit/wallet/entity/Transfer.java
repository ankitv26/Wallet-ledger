package com.ankit.wallet.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter @Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transfers")
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long senderId;
    private Long receiverId;
    private long amount;

    @Version
    private Long version;

    @CreationTimestamp
    @JsonFormat(pattern = "dd-MM-yyyy hh:mm:ss a")
    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt;
}
