package org.example.repository.impl;

import org.example.repository.AccountRepository;
import org.example.model.BankAccount;

import java.util.concurrent.ConcurrentHashMap;

public class AccountRepositoryImpl implements AccountRepository {
    private ConcurrentHashMap<String, BankAccount> accountMap;

    public AccountRepositoryImpl() {
        this.accountMap = new ConcurrentHashMap<>();
    }

    @Override
    public void save(BankAccount account) {
        accountMap.put(account.getAccountNumber(), account);
    }

    @Override
    public BankAccount findByAccountNumber(String accountNumber) {
        return accountMap.get(accountNumber);
    }
}
