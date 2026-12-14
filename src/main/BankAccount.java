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
        deposit(amount, "deposit");
    }

    void deposit(double amount, String type) {
        if (amount > 0) {
            this.balance += amount;
            this.transactions.add(new Transaction(type, amount));
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void withdraw(double amount) {
        withdraw(amount, "withdrawal");
    }

    void withdraw(double amount, String type) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            this.transactions.add(new Transaction(type, amount));
        } else {
            throw new IllegalArgumentException();
        }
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

    public ArrayList<Transaction> getTransactionsByType(String type) {
    ArrayList<Transaction> filteredTransactions = new ArrayList<>();

    for (Transaction transaction : transactions) {
        if (transaction.getTransactionType().equals(type)) {
            filteredTransactions.add(transaction);
        }
    }

    return filteredTransactions;
}

    public String getAccountName() {
    return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }
}
