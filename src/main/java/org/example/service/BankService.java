package org.example.service;

import org.example.repository.AccountRepository;
import org.example.repository.BankRepository;
import org.example.repository.UserRepository;
import org.example.model.Bank;
import org.example.model.BankAccount;
import org.example.model.User;
import org.example.enums.ServerStatus;
import org.example.exception.UPIException;

public class BankService {

    private BankRepository bankRepository;
    private AccountRepository accountRepository;
    private UserRepository userRepository;

    public BankService(BankRepository bankRepository, AccountRepository accountRepository, UserRepository userRepository) {
        this.bankRepository = bankRepository;
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public void addBank(String name) {
        // Check if bank already exists
        Bank existingBank = bankRepository.findByName(name);
        if (existingBank != null) {
            throw new UPIException("Bank " + name + " already exists");
        }
        
        Bank bank = new Bank(name);
        bankRepository.save(bank);
    }

    public void linkBankAccount(String bankName, String accountNumber, double balance, String userPhone, boolean isPrimary) {
        BankAccount existingAccount = accountRepository.findByAccountNumber(accountNumber);
        if (existingAccount != null) {
            throw new UPIException("Bank account " + accountNumber + " is already linked to another user account");
        }
        
        Bank bank = bankRepository.findByName(bankName);
        if (bank == null) {
            throw new UPIException("Bank not found: " + bankName);
        }
        User user = userRepository.findByPhone(userPhone);
        if (user == null) {
            throw new UPIException("User not found: " + userPhone);
        }

        BankAccount bankAccount = new BankAccount(accountNumber, balance, bank, user);
        
        // Save account to repository first
        accountRepository.save(bankAccount);
        
        // Link to user through repository layer (proper separation of concerns)
        userRepository.linkBankAccountToUser(user.getId(), bankAccount);
        
        if (isPrimary) {
            // Set primary account through repository layer
            userRepository.setPrimaryAccount(user.getId(), bankAccount);
        }
    }
    
    public void setBankServerStatus(String bankName, ServerStatus status) {
        Bank bank = bankRepository.findByName(bankName);
        if (bank == null) {
            throw new UPIException("Bank not found: " + bankName);
        }
        bank.setStatus(status);
    }
}
