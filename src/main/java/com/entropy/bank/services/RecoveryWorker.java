package com.entropy.bank.services;

import com.entropy.bank.repositories.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RecoveryWorker {

  private final TransactionRepository txRepo;
  private final TransactionProcessor processor;

  @Scheduled(fixedDelay = 30000) // every 90 sec
  public void recover() {

    var stale = txRepo.findStaleTransactions(LocalDateTime.now().minusMinutes(5));

    for (var tx : stale) {
      processor.process(tx.getId());
    }
  }
}