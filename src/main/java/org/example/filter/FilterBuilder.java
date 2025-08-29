package org.example.filter;

import org.example.model.Transaction;
import java.util.List;

public class FilterBuilder {
    private Filter<Transaction> currentFilter;
    
    public FilterBuilder() {
        this.currentFilter = new TransactionFilter(); // Default filter
    }
    
    public FilterBuilder amountGreaterThan(double amount) {
        currentFilter = currentFilter.and(TransactionFilter.byAmountGreaterThan(amount));
        return this;
    }
    
    public FilterBuilder amountLessThan(double amount) {
        currentFilter = currentFilter.and(TransactionFilter.byAmountLessThan(amount));
        return this;
    }
    
    public FilterBuilder amountBetween(double min, double max) {
        currentFilter = currentFilter.and(TransactionFilter.byAmountBetween(min, max));
        return this;
    }
    
    public FilterBuilder fromUser(String phoneNumber) {
        currentFilter = currentFilter.and(TransactionFilter.byFromUser(phoneNumber));
        return this;
    }
    
    public FilterBuilder toUser(String phoneNumber) {
        currentFilter = currentFilter.and(TransactionFilter.byToUser(phoneNumber));
        return this;
    }
    
    public FilterBuilder byUser(String phoneNumber) {
        currentFilter = currentFilter.and(TransactionFilter.byUser(phoneNumber));
        return this;
    }
    
    public FilterBuilder fromBank(String bankName) {
        currentFilter = currentFilter.and(TransactionFilter.byFromBank(bankName));
        return this;
    }
    
    public FilterBuilder toBank(String bankName) {
        currentFilter = currentFilter.and(TransactionFilter.byToBank(bankName));
        return this;
    }
    
    public FilterBuilder byBank(String bankName) {
        currentFilter = currentFilter.and(TransactionFilter.byBank(bankName));
        return this;
    }
    
    public FilterBuilder byDebit() {
        currentFilter = currentFilter.and(TransactionFilter.byDebit());
        return this;
    }
    
    public FilterBuilder byCredit() {
        currentFilter = currentFilter.and(TransactionFilter.byCredit());
        return this;
    }
    
    public FilterBuilder dateAfter(java.util.Date date) {
        currentFilter = currentFilter.and(TransactionFilter.byDateAfter(date));
        return this;
    }
    
    public FilterBuilder dateBefore(java.util.Date date) {
        currentFilter = currentFilter.and(TransactionFilter.byDateBefore(date));
        return this;
    }
    
    public List<Transaction> build(List<Transaction> transactions) {
        return currentFilter.filter(transactions);
    }
    
    public Filter<Transaction> getFilter() {
        return currentFilter;
    }
} 