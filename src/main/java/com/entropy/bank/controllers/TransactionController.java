package com.entropy.bank.controllers;

import com.entropy.bank.dtos.TransactionReqResponse;
import com.entropy.bank.dtos.TransactionRequest;
import com.entropy.bank.enums.TransactionStatus;
import com.entropy.bank.services.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/transaction")
public class TransactionController {
  private final TransactionService transactionService;

  @PostMapping
  public ResponseEntity<?> transaction(
      @Valid @RequestBody TransactionRequest request) {
    request.setIdempotencyKey(UUID.randomUUID());
    var status = transactionService.submitTransactionRequest(request);
    if (status == TransactionStatus.FAILED)
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
          .body(new TransactionReqResponse(TransactionStatus.FAILED, true));
    return ResponseEntity.status(HttpStatus.CREATED).body(status);
  }
}
