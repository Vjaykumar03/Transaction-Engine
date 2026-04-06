package com.entropy.bank.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ledger")
public class LedgerEntry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "transaction_id")
  private Transaction transaction;

  @ManyToOne
  @JoinColumn(name = "account_id")
  private Account account;

  @Column(name = "amount")
  private BigDecimal amount;

  @Column(name = "created_at", insertable = false)
  private LocalDateTime createdAt;

  public LedgerEntry(Transaction transaction, Account account, BigDecimal amount) {
    this.transaction = transaction;
    this.account = account;
    this.amount = amount;
  }
}