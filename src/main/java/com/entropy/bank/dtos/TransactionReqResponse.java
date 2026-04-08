package com.entropy.bank.dtos;

import com.entropy.bank.enums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransactionReqResponse {
  private TransactionStatus status;
  private Boolean retryable;
}
