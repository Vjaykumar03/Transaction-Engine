package com.entropy.bank.services;

import com.entropy.bank.dtos.TransactionRequest;
import com.entropy.bank.entities.Transaction;
import com.entropy.bank.enums.TransactionStatus;
import com.entropy.bank.repositories.AccountRepository;
import com.entropy.bank.repositories.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;

@RequiredArgsConstructor
@Service
public class TransactionService {
  private final TransactionProcessor processor;
  private final ExecutorService transactionExecutor;
  private final TransactionRepository transactionRepository;
  private final AccountRepository accountRepository;

  @Transactional
  public void submitTransactionRequest(TransactionRequest request) {
    var sender = accountRepository.
        findById(request.getSenderId()).orElseThrow();
    var receiver = accountRepository.
        findById(request.getReceiverId()).orElseThrow();

    if (transactionRepository
        .findByIdempotencyKey(request.getIdempotencyKey())
        .orElse(null) != null) return;

    var transaction = new Transaction(
        request.getIdempotencyKey(),
        sender,
        receiver,
        request.getAmount(),
        TransactionStatus.SUBMITTED
    );
    transactionRepository.saveAndFlush(transaction);

    transactionExecutor.execute(() -> processor.process(transaction.getId()));
  }
}
