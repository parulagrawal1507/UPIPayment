package org.example.model;

import org.example.enums.TransactionType;

import java.util.Date;

public class Transaction {
    private String id;
    private double amount;
    private Date date;
    private TransactionType type;
    private BankAccount fromAccount;
    private BankAccount toAccount;

    public Transaction(double amount, TransactionType type, BankAccount fromAccount, BankAccount toAccount) {
        this.id = java.util.UUID.randomUUID().toString();
        this.amount = amount;
        this.date = new Date();
        this.type = type;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }

    public TransactionType getType() {
        return type;
    }

    public BankAccount getFromAccount() {
        return fromAccount;
    }

    public BankAccount getToAccount() {
        return toAccount;
    }
}
