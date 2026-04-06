package com.entropy.bank.services;

import com.entropy.bank.entities.Transaction;
import com.entropy.bank.enums.TransactionStatus;
import com.entropy.bank.repositories.AccountRepository;
import com.entropy.bank.repositories.LedgerEntryRepository;
import com.entropy.bank.repositories.TransactionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TransactionProcessor {
  private final TransactionRepository transactionRepo;
  private final LedgerEntryRepository ledgerEntryRepo;
  private final EntityManager entityManager;
  @Transactional
  public void execute(Long id) {
    var tx = transactionRepo.findById(id).orElseThrow();

    if (tx.getStatus() == TransactionStatus.SUCCESS) return;

    entityManager.lock(tx.getSender(), LockModeType.PESSIMISTIC_WRITE);
    entityManager.lock(tx.getReceiver(), LockModeType.PESSIMISTIC_WRITE);

    var entries = tx.execute();

    ledgerEntryRepo.saveAll(entries);
    transactionRepo.save(tx);
  }
}
