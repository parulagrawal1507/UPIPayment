package org.example.filter;

import org.example.model.Transaction;
import org.example.enums.TransactionType;

public class TransactionFilter extends BaseFilter<Transaction> {
    
    public TransactionFilter() {
        super(t -> true); // Default filter that accepts all
    }
    
    private TransactionFilter(java.util.function.Predicate<Transaction> predicate) {
        super(predicate);
    }
    
    // Amount-based filters
    public static TransactionFilter byAmountGreaterThan(double amount) {
        return new TransactionFilter(t -> t.getAmount() > amount);
    }
    
    public static TransactionFilter byAmountLessThan(double amount) {
        return new TransactionFilter(t -> t.getAmount() < amount);
    }
    
    public static TransactionFilter byAmountBetween(double min, double max) {
        return new TransactionFilter(t -> t.getAmount() >= min && t.getAmount() <= max);
    }
    
    // User-based filters
    public static TransactionFilter byFromUser(String phoneNumber) {
        return new TransactionFilter(t -> t.getFromAccount().getOwner().getPhoneNumber().equals(phoneNumber));
    }
    
    public static TransactionFilter byToUser(String phoneNumber) {
        return new TransactionFilter(t -> t.getToAccount().getOwner().getPhoneNumber().equals(phoneNumber));
    }
    
    public static TransactionFilter byUser(String phoneNumber) {
        return new TransactionFilter(t -> 
            t.getFromAccount().getOwner().getPhoneNumber().equals(phoneNumber) ||
            t.getToAccount().getOwner().getPhoneNumber().equals(phoneNumber)
        );
    }
    
    // Bank-based filters
    public static TransactionFilter byFromBank(String bankName) {
        return new TransactionFilter(t -> t.getFromAccount().getBank().getName().equalsIgnoreCase(bankName));
    }
    
    public static TransactionFilter byToBank(String bankName) {
        return new TransactionFilter(t -> t.getToAccount().getBank().getName().equalsIgnoreCase(bankName));
    }
    
    public static TransactionFilter byBank(String bankName) {
        return new TransactionFilter(t -> 
            t.getFromAccount().getBank().getName().equalsIgnoreCase(bankName) ||
            t.getToAccount().getBank().getName().equalsIgnoreCase(bankName)
        );
    }
    
    // Transaction type filters
    public static TransactionFilter byType(TransactionType type) {
        return new TransactionFilter(t -> t.getType() == type);
    }
    
    public static TransactionFilter byDebit() {
        return byType(TransactionType.DEBIT);
    }
    
    public static TransactionFilter byCredit() {
        return byType(TransactionType.CREDIT);
    }
    
    // Date-based filters (extensible for future)
    public static TransactionFilter byDateAfter(java.util.Date date) {
        return new TransactionFilter(t -> t.getDate().after(date));
    }
    
    public static TransactionFilter byDateBefore(java.util.Date date) {
        return new TransactionFilter(t -> t.getDate().before(date));
    }
} 