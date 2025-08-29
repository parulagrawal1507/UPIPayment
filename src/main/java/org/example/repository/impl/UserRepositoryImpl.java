package org.example.repository.impl;

import org.example.repository.UserRepository;
import org.example.model.User;
import org.example.model.BankAccount;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class UserRepositoryImpl implements UserRepository {
    private Map<String, User> userMap;
    private Map<String, User> phoneMap;

    public UserRepositoryImpl() {
        this.userMap = new ConcurrentHashMap<>();
        this.phoneMap = new ConcurrentHashMap<>();
    }

    @Override
    public void save(User user) {
        userMap.put(user.getId(), user);
        phoneMap.put(user.getPhoneNumber(), user);
    }

    @Override
    public User findById(String id) {
        return userMap.get(id);
    }

    @Override
    public User findByPhone(String phone) {
        return phoneMap.get(phone);
    }

    @Override
    public void linkBankAccountToUser(String userId, BankAccount bankAccount) {
        User user = userMap.get(userId);
        if (user != null) {
            user.getBankAccounts().add(bankAccount);
        }
    }

    @Override
    public void setPrimaryAccount(String userId, BankAccount primaryAccount) {
        User user = userMap.get(userId);
        if (user != null) {
            // Set all accounts as non-primary first
            user.getBankAccounts().forEach(acc -> acc.setPrimary(false));
            // Set the specified account as primary
            primaryAccount.setPrimary(true);
        }
    }
}
