package com.entropy.bank.services;

import com.entropy.bank.entities.Account;
import com.entropy.bank.entities.AccountNumberSeq;
import com.entropy.bank.enums.AccountStatus;
import com.entropy.bank.enums.AccountType;
import com.entropy.bank.enums.Currency;
import com.entropy.bank.repositories.AccountNumberSeqRepository;
import com.entropy.bank.repositories.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Service
public class AccountService {
  private final AccountNumberSeqRepository seqRepo;
  private final AccountRepository accountRepository;

  public Account getAccount(Long id) {
    return accountRepository.findById(id).orElseThrow();
  }

  public Account getAccount(String accountNumber) {
    return accountRepository.findByAccountNumber(accountNumber).orElseThrow();
  }

  public Account createAccount() {
    var seq = seqRepo.save(new AccountNumberSeq());
    String accNo = String.format("%011d", seq.getId());

    var account = new Account(
        accNo,
        AccountType.INTERNAL,
        BigDecimal.ZERO,
        Currency.INR,
        AccountStatus.ACTIVE
    );
    accountRepository.saveAndFlush(account);
    return account;
  }
}
