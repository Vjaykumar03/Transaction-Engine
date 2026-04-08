package com.entropy.bank.services;

import com.entropy.bank.enums.TransactionStatus;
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
  @Transactional
  public void process(Long id) {
    var tx = transactionRepo.findByIdForUpdate(id).orElseThrow();
    if (tx.getStatus() == TransactionStatus.SUCCESS) return;
    tx.setStatus(TransactionStatus.RUNNING);
    try {
      var entries = tx.execute();
      ledgerEntryRepo.saveAll(entries);
      transactionRepo.save(tx);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      tx.setStatus(TransactionStatus.FAILED);
    }
  }
}
