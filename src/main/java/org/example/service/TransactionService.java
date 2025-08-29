package org.example.service;

import org.example.repository.AccountRepository;
import org.example.repository.TransactionRepository;
import org.example.repository.UserRepository;
import org.example.enums.TransactionType;
import org.example.model.BankAccount;
import org.example.model.Transaction;
import org.example.model.User;
import org.example.psp.PSPInterface;
import org.example.exception.UPIException;

import java.util.List;

public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PSPInterface pspInterface;

    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository, AccountRepository accountRepository, PSPInterface pspInterface) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.pspInterface = pspInterface;
    }

    public void makePayment(String fromPhone, String toPhone, double amount) throws Exception {
        User fromUser = userRepository.findByPhone(fromPhone);
        User toUser = userRepository.findByPhone(toPhone);

        if (fromUser == null || toUser == null) {
            throw new UPIException("User not found");
        }

        BankAccount fromAccount = fromUser.getBankAccounts().stream().filter(BankAccount::isPrimary).findFirst().orElse(null);
        BankAccount toAccount = toUser.getBankAccounts().stream().filter(BankAccount::isPrimary).findFirst().orElse(null);

        if (fromAccount == null || toAccount == null) {
            throw new UPIException("Primary account not found for one of the users");
        }

        pspInterface.processPayment(fromAccount, toAccount, amount);

        Transaction transaction = new Transaction(amount, TransactionType.DEBIT, fromAccount, toAccount);
        transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionHistory(String phone) {
        User user = userRepository.findByPhone(phone);
        if (user == null) {
            throw new UPIException("User not found");
        }
        return transactionRepository.findByUserId(user.getId());
    }

    public List<Transaction> getTransactionHistory(String phone, String bankName) {
        User user = userRepository.findByPhone(phone);
        if (user == null) {
            throw new UPIException("User not found");
        }
        return transactionRepository.findByUserIdAndBank(user.getId(), bankName);
    }
} 