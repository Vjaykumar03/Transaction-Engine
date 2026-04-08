package com.entropy.bank.repositories;

import com.entropy.bank.entities.IdempotencyKey;
import com.entropy.bank.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IdempotencyKeyRepository extends JpaRepository<IdempotencyKey, UUID> {

  Optional<IdempotencyKey> findByTransaction(Transaction transaction);
}