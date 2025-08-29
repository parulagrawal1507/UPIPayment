package org.example.repository.impl;

import org.example.repository.TransactionRepository;
import org.example.model.Transaction;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionRepositoryImpl implements TransactionRepository {
    private Map<String, Transaction> transactionMap;
    private Map<String, List<Transaction>> userTransactionMap;

    public TransactionRepositoryImpl() {
        this.transactionMap = new ConcurrentHashMap<>();
        this.userTransactionMap = new ConcurrentHashMap<>();
    }

    @Override
    public void save(Transaction transaction) {
        transactionMap.put(transaction.getId(), transaction);
        String fromUserId = transaction.getFromAccount().getOwner().getId();
        String toUserId = transaction.getToAccount().getOwner().getId();

        userTransactionMap.computeIfAbsent(fromUserId, k -> new ArrayList<>()).add(transaction);
        userTransactionMap.computeIfAbsent(toUserId, k -> new ArrayList<>()).add(transaction);
    }

    @Override
    public Transaction findById(String id) {
        return transactionMap.get(id);
    }

    @Override
    public List<Transaction> findByUserId(String userId) {
        return userTransactionMap.get(userId);
    }

    @Override
    public List<Transaction> findByUserIdAndBank(String userId, String bankName) {
        return userTransactionMap.get(userId).stream()
                .filter(t -> t.getFromAccount().getBank().getName().equals(bankName) || t.getToAccount().getBank().getName().equals(bankName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactionMap.values());
    }
}
