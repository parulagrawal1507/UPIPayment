package org.example.psp;

import org.example.model.BankAccount;
import org.example.model.Transaction;
import org.example.enums.TransactionType;

public interface PSPInterface {
    void processPayment(BankAccount fromAccount, BankAccount toAccount, double amount) throws Exception;
    boolean isBankServerUp(String bankName);
    void validateAccount(BankAccount account) throws Exception;
} 