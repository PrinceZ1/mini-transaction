package com.princez1.mini_transaction.repository;

import com.princez1.mini_transaction.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findByUserId(int userId);

    Optional<Transaction> findOneByIdempotentKey(String idempotentKey);
}
