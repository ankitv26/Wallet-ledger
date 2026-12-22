package com.ankit.wallet.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "refresh")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String refreshToken;
    private Instant exp;
    @CreationTimestamp
    @Column(name = "created_at")
    @JsonFormat(pattern = "dd-MM-yyyy hh:mm:ss a")
    private Instant createdAt;
    @UpdateTimestamp
    @Column(name = "update_at")
    @JsonFormat(pattern = "dd-MM-yyyy hh:mm:ss a")
    private Instant updatedAt;

    @OneToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}
