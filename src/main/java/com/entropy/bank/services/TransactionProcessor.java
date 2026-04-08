package com.entropy.bank.services;

import com.entropy.bank.entities.IdempotencyKeyStatus;
import com.entropy.bank.enums.TransactionStatus;
import com.entropy.bank.repositories.IdempotencyKeyRepository;
import com.entropy.bank.repositories.LedgerEntryRepository;
import com.entropy.bank.repositories.TransactionRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TransactionProcessor {
  private final TransactionRepository transactionRepo;
  private final LedgerEntryRepository ledgerEntryRepo;
  private final EntityManager entityManager;
  private final IdempotencyKeyRepository idempotencyKeyRepository;

  @Transactional
  public void process(Long id) {
    var tx = transactionRepo.findByIdForUpdate(id).orElseThrow();
    var key = idempotencyKeyRepository.findByTransaction(tx).orElseThrow();
    if (tx.getStatus() == TransactionStatus.SUCCESS) return; //notify user
    tx.setStatus(TransactionStatus.RUNNING);
    try {
      var entries = tx.execute();
      ledgerEntryRepo.saveAll(entries);
      transactionRepo.save(tx);

      key.setStatus(IdempotencyKeyStatus.COMPLETED);
      idempotencyKeyRepository.save(key);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      key.setStatus(IdempotencyKeyStatus.FAILED);
      tx.setStatus(TransactionStatus.FAILED);
    }
    // notify user
  }
}
