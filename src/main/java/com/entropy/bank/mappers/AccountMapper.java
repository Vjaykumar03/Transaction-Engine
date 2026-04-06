package com.entropy.bank.mappers;

import com.entropy.bank.dtos.AccountDto;
import com.entropy.bank.entities.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {
  AccountDto toDto(Account account);
}
