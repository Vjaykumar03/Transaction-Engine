package com.entropy.bank.controllers;

import com.entropy.bank.dtos.AccountDto;
import com.entropy.bank.entities.Account;
import com.entropy.bank.entities.AccountNumberSeq;
import com.entropy.bank.enums.AccountStatus;
import com.entropy.bank.enums.AccountType;
import com.entropy.bank.enums.Currency;
import com.entropy.bank.mappers.AccountMapper;
import com.entropy.bank.repositories.AccountNumberSeqRepository;
import com.entropy.bank.repositories.AccountRepository;
import com.entropy.bank.services.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;

@RequiredArgsConstructor
@RestController
@RequestMapping("/account")
public class AccountController {
  private final AccountService accService;
  private final AccountMapper accountMapper;

  @GetMapping
  public ResponseEntity<AccountDto> getAccount(
      @PathVariable String accountNumber) {
    var account = accService.getAccount(accountNumber);
    return ResponseEntity.ok(accountMapper.toDto(account));
  }

  @PostMapping
  public ResponseEntity<Void> createAccount(
      UriComponentsBuilder uriComponentsBuilder
  ) {
    var account = accService.createAccount();

    var uri = uriComponentsBuilder.path("/account/{accNo}").buildAndExpand(account.getId()).toUri();
    return ResponseEntity.created(uri).build();
  }
}
