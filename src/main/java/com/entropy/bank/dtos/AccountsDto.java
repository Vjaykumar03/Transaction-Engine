package com.entropy.bank.dtos;

import com.entropy.bank.entities.Account;
import lombok.Data;

@Data
public class AccountsDto {
  private Account sender;
  private Account receiver;
}
