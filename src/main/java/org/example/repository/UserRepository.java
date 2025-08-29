package org.example.repository;

import org.example.model.User;
import org.example.model.BankAccount;

public interface UserRepository {
    void save(User user);
    User findById(String id);
    User findByPhone(String phone);
    void linkBankAccountToUser(String userId, BankAccount bankAccount);
    void setPrimaryAccount(String userId, BankAccount primaryAccount);
} 