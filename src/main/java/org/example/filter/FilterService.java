package org.example.filter;

import org.example.model.Transaction;
import org.example.model.User;
import org.example.model.BankAccount;
import org.example.enums.TransactionType;

import java.util.List;
import java.util.Date;

public class FilterService {
    
    // Transaction filtering with new SOLID-compliant system
    public static List<Transaction> filterTransactions(List<Transaction> transactions, Filter<Transaction> filter) {
        return filter.filter(transactions);
    }
    
    // Convenience methods using FilterBuilder
    public static List<Transaction> getTransactionsByUser(List<Transaction> transactions, String phoneNumber) {
        return new FilterBuilder()
            .byUser(phoneNumber)
            .build(transactions);
    }
    
    public static List<Transaction> getTransactionsByAmountRange(List<Transaction> transactions, double min, double max) {
        return new FilterBuilder()
            .amountBetween(min, max)
            .build(transactions);
    }
    
    public static List<Transaction> getDebitTransactions(List<Transaction> transactions) {
        return new FilterBuilder()
            .byDebit()
            .build(transactions);
    }
    
    public static List<Transaction> getCreditTransactions(List<Transaction> transactions) {
        return new FilterBuilder()
            .byCredit()
            .build(transactions);
    }
    
    public static List<Transaction> getTransactionsByBank(List<Transaction> transactions, String bankName) {
        return new FilterBuilder()
            .byBank(bankName)
            .build(transactions);
    }
    
    public static List<Transaction> getTransactionsByDateRange(List<Transaction> transactions, Date from, Date to) {
        return new FilterBuilder()
            .dateAfter(from)
            .dateBefore(to)
            .build(transactions);
    }
    
    // Complex filter examples
    public static List<Transaction> getHighValueDebitTransactions(List<Transaction> transactions, double threshold) {
        return new FilterBuilder()
            .byDebit()
            .amountGreaterThan(threshold)
            .build(transactions);
    }
    
    public static List<Transaction> getTransactionsByUserAndBank(List<Transaction> transactions, String phoneNumber, String bankName) {
        return new FilterBuilder()
            .byUser(phoneNumber)
            .byBank(bankName)
            .build(transactions);
    }
    
    // Legacy methods for backward compatibility (can be removed later)
    @Deprecated
    public static List<Transaction> filterTransactions(List<Transaction> transactions, java.util.function.Predicate<Transaction> predicate) {
        return transactions.stream().filter(predicate).collect(java.util.stream.Collectors.toList());
    }
    
    @Deprecated
    public static List<User> filterUsers(List<User> users, java.util.function.Predicate<User> predicate) {
        return users.stream().filter(predicate).collect(java.util.stream.Collectors.toList());
    }
    
    @Deprecated
    public static List<BankAccount> filterBankAccounts(List<BankAccount> accounts, java.util.function.Predicate<BankAccount> predicate) {
        return accounts.stream().filter(predicate).collect(java.util.stream.Collectors.toList());
    }
} 