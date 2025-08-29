package org.example.psp;

import org.example.model.BankAccount;
import org.example.enums.UserStatus;
import org.example.enums.ServerStatus;
import org.example.exception.UPIException;
import org.example.exception.InsufficientBalanceException;

public class DefaultPSPImpl implements PSPInterface {
    
    @Override
    public void processPayment(BankAccount fromAccount, BankAccount toAccount, double amount) throws Exception {
        Thread.sleep(3000);
        
        validateAccount(fromAccount);
        validateAccount(toAccount);
        
        if (fromAccount.getBank().getStatus() == ServerStatus.DOWN || toAccount.getBank().getStatus() == ServerStatus.DOWN) {
            throw new UPIException("Bank server is down for one of the accounts");
        }
        
        if (fromAccount.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance in account: " + fromAccount.getAccountNumber());
        }
        
        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }
    
    @Override
    public boolean isBankServerUp(String bankName) {
        return true;
    }
    
    @Override
    public void validateAccount(BankAccount account) throws Exception {
        if (account.getOwner().getStatus() != UserStatus.ACTIVATED) {
            throw new UPIException("User account is not active: " + account.getOwner().getPhoneNumber());
        }
        
        if (account.getBank().getStatus() == ServerStatus.DOWN) {
            throw new UPIException("Bank server is down: " + account.getBank().getName());
        }
    }
} 