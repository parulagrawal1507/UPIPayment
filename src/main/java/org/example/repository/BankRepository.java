package org.example.repository;

import org.example.model.Bank;

public interface BankRepository {
    void save(Bank bank);
    Bank findByName(String name);
}
