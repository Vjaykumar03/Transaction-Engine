package com.entropy.bank.services;

import com.entropy.bank.dtos.AccountsDto;
import com.entropy.bank.dtos.TransactionRequest;
import com.entropy.bank.entities.Account;
import com.entropy.bank.entities.Transaction;
import com.entropy.bank.enums.TransactionStatus;
import com.entropy.bank.repositories.AccountRepository;
import com.entropy.bank.repositories.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

@RequiredArgsConstructor
@Service
public class TransactionService {
  private final TransactionProcessor processor;
  private final ExecutorService transactionExecutor;
  private final TransactionRepository transactionRepository;
  private final AccountRepository accountRepository;

  @Transactional
  public TransactionStatus submitTransactionRequest(TransactionRequest request) {

    var tx = transactionRepository
        .findByIdempotencyKey(request.getIdempotencyKey())
        .orElse(null);

    if (tx.getStatus() != null) return tx.getStatus();

    var accounts = getAccounts(request);

    var sender = accounts.getSender();
    var receiver = accounts.getReceiver();

    var transaction = new Transaction(
        request.getIdempotencyKey(),
        sender,
        receiver,
        request.getAmount(),
        TransactionStatus.SUBMITTED
    );

    try {
      transactionRepository.save(transaction);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return TransactionStatus.FAILED;
    }

    transactionExecutor.execute(() -> processor.process(transaction.getId()));

    return transaction.getStatus();
  }

  private AccountsDto getAccounts(TransactionRequest req) {
    List<Account> accounts;
    try {
      accounts = accountRepository
          .findAllById(List.of(req.getSenderId(), req.getReceiverId()));
    } catch (Exception e) {
      throw new RuntimeException("DB error");
    }

    if (accounts.isEmpty()) throw new RuntimeException("Invalid Accounts");

    if (accounts.size() < 2) {
      var invalidAcc = accounts.getFirst().getId() == req.getSenderId() ?
          req.getSenderId().toString() : req.getReceiverId().toString();

      throw new RuntimeException("Invalid Acc: " + invalidAcc);
    }

    var validAccounts = new AccountsDto();
    if (accounts.getFirst().getId() == req.getSenderId()) {
      validAccounts.setSender(accounts.getFirst());
      validAccounts.setReceiver(accounts.getLast());
    } else {
      validAccounts.setSender(accounts.getLast());
      validAccounts.setReceiver(accounts.getFirst());
    }

    return validAccounts;
  }

}
