package org.example.repository;

import org.example.model.BankAccount;

public interface AccountRepository {
    void save(BankAccount account);
    BankAccount findByAccountNumber(String accountNumber);
}
