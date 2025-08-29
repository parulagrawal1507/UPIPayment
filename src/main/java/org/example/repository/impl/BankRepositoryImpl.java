package org.example.repository.impl;

import org.example.repository.BankRepository;
import org.example.model.Bank;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class BankRepositoryImpl implements BankRepository {
    private Map<String, Bank> bankMap;

    public BankRepositoryImpl() {
        this.bankMap = new ConcurrentHashMap<>();
    }

    @Override
    public void save(Bank bank) {
        bankMap.put(bank.getName(), bank);
    }

    @Override
    public Bank findByName(String name) {
        return bankMap.get(name);
    }
}
