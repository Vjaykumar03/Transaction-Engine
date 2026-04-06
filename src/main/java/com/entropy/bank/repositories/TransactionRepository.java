package com.entropy.bank.repositories;

import com.entropy.bank.entities.Transaction;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
  @Query("""
      SELECT t FROM Transaction t
      JOIN FETCH t.sender
      JOIN FETCH t.receiver
      WHERE t.id = :id
      """)
  Optional<Transaction> findTransactionByIdWithAccounts(@Param(value = "id") Long id);

  @Query("""
      SELECT t FROM Transaction t
      WHERE t.status IN ('SUBMITTED', 'RUNNING')
      AND t.updatedAt < :threshold
      """)
  List<Transaction> findStaleTransactions(LocalDateTime threshold);

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("""
      SELECT t FROM Transaction t
      JOIN FETCH t.sender
      JOIN FETCH t.receiver
      WHERE t.id = :id
      """)
  Optional<Transaction> findByIdForUpdate(@Param("id") Long id);

  Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
}