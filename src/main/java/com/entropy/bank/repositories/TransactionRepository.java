package com.entropy.bank.repositories;

import com.entropy.bank.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
  @Query("""
SELECT t FROM Transaction t
JOIN FETCH t.sender
JOIN FETCH t.receiver
WHERE t.id = :id
""")
  Optional<Transaction> findTransactionByIdWithAccounts(@Param(value = "id") Long id);
}