package org.example.model;

import org.example.exception.InsufficientBalanceException;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private Bank bank;
    private User owner;
    private boolean isPrimary;

    public BankAccount(String accountNumber, double initialBalance, Bank bank, User owner) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.bank = bank;
        this.owner = owner;
        this.isPrimary = false;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Bank getBank() {
        return bank;
    }

    public User getOwner() {
        return owner;
    }

    public boolean isPrimary() {
        return isPrimary;
    }

    public void setPrimary(boolean primary) {
        isPrimary = primary;
    }

    public synchronized void deposit(double amount) {
        this.balance += amount;
    }

    public synchronized void withdraw(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
        } else {
            throw new InsufficientBalanceException("Insufficient funds in account " + accountNumber);
        }
    }
}