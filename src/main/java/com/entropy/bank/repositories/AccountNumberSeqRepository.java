package com.entropy.bank.repositories;

import com.entropy.bank.entities.AccountNumberSeq;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountNumberSeqRepository extends JpaRepository<AccountNumberSeq, Long> {
}