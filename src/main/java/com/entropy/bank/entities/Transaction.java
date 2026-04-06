package com.entropy.bank.entities;

import com.entropy.bank.enums.TransactionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "transactions")
public class Transaction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Column(name = "idempotency_key")
  private String idempotencyKey;

  @ManyToOne
  @JoinColumn(name = "from_account_id")
  private Account sender;

  @ManyToOne
  @JoinColumn(name = "to_account_id")
  private Account receiver;

  @Column(name = "amount")
  private BigDecimal amount;

  @Column(name = "status")
  @Enumerated(EnumType.STRING)
  private TransactionStatus status;

  @Column(name = "counterparty_name")
  private String counterpartyName;

  @Column(name = "counterparty_account_number")
  private String counterpartyAccountNumber;

  @Column(name = "counterparty_bank_code")
  private String counterpartyBankCode;

  @Column(name = "external_reference")
  private String externalReference;

  @Column(name = "created_at", insertable = false, nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", insertable = false, nullable = false)
  private LocalDateTime updatedAt;

  public Transaction(String idempotencyKey,
                     Account sender,
                     Account receiver,
                     BigDecimal amount,
                     TransactionStatus status) {
    this.idempotencyKey = idempotencyKey;
    this.sender = sender;
    this.receiver = receiver;
    this.amount = amount;
    this.status = status;
  }

  public List<LedgerEntry> execute() {
    var senderEntry = new LedgerEntry(this, sender, amount.negate());
    var receiverEntry = new LedgerEntry(this, receiver, amount);

    if (sender.getBalance().compareTo(amount) < 0)
      throw new RuntimeException("Insufficient Balance");

    sender.setBalance(sender.getBalance().subtract(amount));
    receiver.setBalance(receiver.getBalance().add(amount));

    status = TransactionStatus.SUCCESS;
    return List.of(senderEntry, receiverEntry);
  }

}