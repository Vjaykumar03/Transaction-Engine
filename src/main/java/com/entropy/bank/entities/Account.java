package com.entropy.bank.entities;

import com.entropy.bank.enums.AccountStatus;
import com.entropy.bank.enums.AccountType;
import com.entropy.bank.enums.Currency;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private long id;

  @Column(name = "account_number")
  private String accountNumber;

  @Column(name = "type")
  @Enumerated(value = EnumType.STRING)
  private AccountType type;

  @Column(name = "balance")
  private BigDecimal balance;

  @Column(name = "currency")
  @Enumerated(value = EnumType.STRING)
  private Currency currency;

  @Column(name = "status")
  @Enumerated(value = EnumType.STRING)
  private AccountStatus status;

  @Column(name = "external_bank_code")
  private String externalBankCode;

  @Column(name = "created_at", insertable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", insertable = false)
  private LocalDateTime updatedAt;

  public Account(String accountNumber,
                 AccountType type,
                 BigDecimal balance,
                 Currency currency,
                 AccountStatus status) {
    this.accountNumber = accountNumber;
    this.type = type;
    this.balance = balance;
    this.currency = currency;
    this.status = status;
  }
}
