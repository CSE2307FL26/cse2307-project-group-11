package main;

import java.util.ArrayList;

public class BankAccount {

    private double balance;
    private String accountName;
    private final ArrayList<Transaction> transactions;

    public BankAccount() {
        this.balance = 0;
        this.accountName = "Bank Account";
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            this.transactions.add(new Transaction("deposit", amount));
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void renameAccount(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name.");
        }
        this.accountName = newName;
    }

    public void transferMoney(BankAccount toAccount, double amount) {
        BankAccount fromAccount = this;
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid transfer amount.");
        }

        if (amount > fromAccount.getBalance()) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

    // Charged fees can go negative if needed
    public void chargeFee(double amount) {
        this.balance -= amount;
    }

    public double getBalance() {
        return this.balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactions;
    }

    public String getAccountName() {
    return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }
}
