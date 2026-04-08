package com.entropy.bank.dtos;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class TransactionRequest {
  @NotNull(message = "invalid account number")
  @Positive(message = "invalid account number")
  @Digits(message = "invalid account number", integer = 11, fraction = 0)
  private Long senderId;

  @NotNull(message = "invalid account number")
  @Positive(message = "invalid account number")
  @Digits(message = "invalid account number", integer = 11, fraction = 0)
  private Long receiverId;

  @NotNull
  @Positive(message = "amount cannot be negative")
  private BigDecimal amount;

//  @NotBlank
  private UUID idempotencyKey;
}
