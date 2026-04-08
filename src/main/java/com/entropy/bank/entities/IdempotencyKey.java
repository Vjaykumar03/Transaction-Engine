package com.entropy.bank.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "idempotency_keys")
public class IdempotencyKey {
  @Id
  @Column(name = "idempotency_key")
  private UUID key;

  @OneToOne
  @JoinColumn(name = "transaction_id")
  private Transaction transaction;

  @Column(name = "status")
  @Enumerated(value = EnumType.STRING)
  private IdempotencyKeyStatus status;

  @Column(name = "expires_at", insertable = false)
  private LocalDateTime expiresAt;

  @Column(name = "created_at", insertable = false, nullable = false, updatable = false)
  private LocalDateTime createdAt;

  public IdempotencyKey(UUID key, Transaction transaction, IdempotencyKeyStatus status) {
    this.key = key;
    this.transaction = transaction;
    this.status = status;
  }
}
