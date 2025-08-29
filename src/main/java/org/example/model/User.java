package org.example.model;

import org.example.enums.UserStatus;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String phoneNumber;
    private UserStatus status;
    private List<BankAccount> bankAccounts;

    public User(String name, String phoneNumber) {
        this.id = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.status = UserStatus.ACTIVATED;
        this.bankAccounts = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public List<BankAccount> getBankAccounts() {
        return bankAccounts;
    }
}
