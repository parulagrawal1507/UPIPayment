package org.example.repository;

import org.example.model.Transaction;

import java.util.List;

public interface TransactionRepository {
    void save(Transaction transaction);
    Transaction findById(String id);
    List<Transaction> findByUserId(String userId);
    List<Transaction> findByUserIdAndBank(String userId, String bankName);
    List<Transaction> getAllTransactions();
}
