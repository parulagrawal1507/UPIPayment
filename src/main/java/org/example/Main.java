package org.example;

import org.example.repository.AccountRepository;
import org.example.repository.BankRepository;
import org.example.repository.TransactionRepository;
import org.example.repository.UserRepository;
import org.example.repository.impl.AccountRepositoryImpl;
import org.example.repository.impl.BankRepositoryImpl;
import org.example.repository.impl.TransactionRepositoryImpl;
import org.example.repository.impl.UserRepositoryImpl;
import org.example.service.BankService;
import org.example.service.TransactionService;
import org.example.service.UserService;
import org.example.model.Transaction;
import org.example.psp.PSPInterface;
import org.example.psp.DefaultPSPImpl;
import org.example.exception.UPIException;
import org.example.exception.InsufficientBalanceException;
import org.example.filter.FilterService;
import org.example.enums.ServerStatus;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize repositories and services
        UserRepository userRepository = new UserRepositoryImpl();
        BankRepository bankRepository = new BankRepositoryImpl();
        AccountRepository accountRepository = new AccountRepositoryImpl();
        TransactionRepository transactionRepository = new TransactionRepositoryImpl();
        
        PSPInterface defaultPSP = new DefaultPSPImpl();

        UserService userService = new UserService(userRepository);
        BankService bankService = new BankService(bankRepository, accountRepository, userRepository);
        TransactionService transactionService = new TransactionService(transactionRepository, userRepository, accountRepository, defaultPSP);

        System.out.println("Happy Path Flow");
        happyPathFlow(userService, bankService, transactionService, accountRepository);

        System.out.println("Duplicate Phone Number Validation");
        duplicatePhoneNumber(userService);

        System.out.println("Duplicate Bank Account Validation");
        duplicateBankAccount(userService, bankService);

        System.out.println("User Activation/Deactivation");
        try {
            userService.onboardUser("Eve", "444555666");
            bankService.linkBankAccount("HDFC", "HDFC002", 1500, "444555666", true);
            
            System.out.println("Eve status before deactivation: " + userService.findByPhone("444555666").getStatus());
            userService.deactivateUser("444555666");
            System.out.println("Eve status after deactivation: " + userService.findByPhone("444555666").getStatus());
            
            // Try payment from deactivated account
            System.out.println("Attempting payment from deactivated account...");
            transactionService.makePayment("444555666", "123456789", 100);
            System.out.println("ERROR: Should have thrown exception for deactivated account");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage() + "\n");
        }

        // Test Case 5: Payment to Inactive Account
        System.out.println("Test Case 5: Payment to Inactive Account");
        try {
            userService.onboardUser("Frank", "777888999");
            bankService.linkBankAccount("ICICI", "ICICI002", 800, "777888999", true);
            userService.deactivateUser("777888999");
            
            System.out.println("Attempting payment to deactivated account...");
            transactionService.makePayment("123456789", "777888999", 100);
            System.out.println("ERROR: Should have thrown exception for payment to deactivated account");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage() + "\n");
        }

        // Test Case 6: Insufficient Balance
        System.out.println("Test Case 6: Insufficient Balance");
        try {
            transactionService.makePayment("987654321", "123456789", 1000);
            System.out.println("ERROR: Should have thrown exception for insufficient balance");
        } catch (InsufficientBalanceException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage() + "\n");
        }

        // Test Case 7: Bank Server Down
        System.out.println("Test Case 7: Bank Server Down");
        try {
            userService.onboardUser("Grace", "555666777");
            bankService.linkBankAccount("HDFC", "HDFC003", 2000, "555666777", true);
            
            // Bring down HDFC server
            bankService.setBankServerStatus("HDFC", ServerStatus.DOWN);
            System.out.println("HDFC server status: " + bankRepository.findByName("HDFC").getStatus());
            
            System.out.println("Attempting payment when bank server is down...");
            transactionService.makePayment("555666777", "123456789", 100);
            System.out.println("ERROR: Should have thrown exception for bank server down");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage() + "\n");
        }

        // Test Case 8: Transaction History and Filtering
        System.out.println("Test Case 8: Transaction History and Filtering");
        try {
            List<Transaction> allTransactions = transactionRepository.getAllTransactions();
            System.out.println("Total transactions: " + allTransactions.size());
            
            // Filter transactions by user
            List<Transaction> namanTransactions = FilterService.getTransactionsByUser(allTransactions, "123456789");
            System.out.println("Naman's transactions: " + namanTransactions.size());
            
            // Filter high value transactions
            List<Transaction> highValueTransactions = FilterService.getHighValueDebitTransactions(allTransactions, 200);
            System.out.println("High value transactions (>200): " + highValueTransactions.size());
            
            // Filter by bank
            List<Transaction> hdfcTransactions = FilterService.getTransactionsByBank(allTransactions, "HDFC");
            System.out.println("HDFC transactions: " + hdfcTransactions.size() + "\n");
        } catch (Exception e) {
            System.out.println("Filtering Error: " + e.getMessage() + "\n");
        }

        // Test Case 9: Reactivate User and Continue
        System.out.println("Test Case 9: Reactivate User and Continue");
        try {
            userService.activateUser("444555666"); // Reactivate Eve
            System.out.println("Eve status after reactivation: " + userService.findByPhone("444555666").getStatus());
            
            System.out.println("Making payment from reactivated account...");
            transactionService.makePayment("444555666", "123456789", 100);
            System.out.println("Payment from reactivated account successful!");
            
            System.out.println("Final balances:");
            System.out.println("Naman: " + accountRepository.findByAccountNumber("HDFC001").getBalance());
            System.out.println("Eve: " + accountRepository.findByAccountNumber("HDFC002").getBalance() + "\n");
        } catch (Exception e) {
            System.out.println("Reactivation Error: " + e.getMessage() + "\n");
        }

        // Test Case 10: Duplicate Bank Validation
        System.out.println("Test Case 10: Duplicate Bank Validation");
        try {
            bankService.addBank("HDFC");
            System.out.println("ERROR: Should have thrown exception for duplicate bank");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        }
    }

    private static void duplicateBankAccount(UserService userService, BankService bankService) {
        try {
            userService.onboardUser("David", "111222333");
            bankService.linkBankAccount("HDFC", "HDFC001", 2000, "111222333", true);
            System.out.println("ERROR: Should have thrown exception for duplicate account number");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        }
    }

    private static void duplicatePhoneNumber(UserService userService) {
        try {
            userService.onboardUser("Charlie", "123456789");
            System.out.println("ERROR: Should have thrown exception for duplicate phone number");
        } catch (UPIException e) {
            System.out.println("Exception caught: " + e.getMessage() + "\n");
        }
    }

    private static void happyPathFlow(UserService userService, BankService bankService, TransactionService transactionService, AccountRepository accountRepository) {
        try {
            userService.onboardUser("Naman", "123456789");
            userService.onboardUser("testerAccount", "987654321");

            bankService.addBank("HDFC");
            bankService.addBank("ICICI");

            bankService.linkBankAccount("HDFC", "HDFC001", 1000, "123456789", true);
            bankService.linkBankAccount("ICICI", "ICICI001", 500, "987654321", true);

            System.out.println("Making payment from Naman to testerAccount...");
            transactionService.makePayment("123456789", "987654321", 300);
            System.out.println("Payment successful!");

            System.out.println("Naman balance: " + accountRepository.findByAccountNumber("HDFC001").getBalance());
            System.out.println("testerAccount balance: " + accountRepository.findByAccountNumber("ICICI001").getBalance() + "\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }
}