package main;

import java.util.ArrayList;

public class BankAccount {

    private double balance;
    private String accountName;
    private boolean isFrozen;
    private final ArrayList<Transaction> transactions;

    public BankAccount() {
        this.balance = 0;
        this.accountName = "Bank Account";
        this.transactions = new ArrayList<>();
        this.isFrozen = false;
    }

    public void deposit(double amount) throws IllegalArgumentException, IllegalStateException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Must enter a positive value");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount,this, this));
    }

    public void withdraw(double amount) throws IllegalArgumentException, IllegalStateException{
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Must be a positive number that's at most " + balance);
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount, this, this));
    }

    public void renameAccount(String newName) throws IllegalArgumentException, IllegalStateException{
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name.");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        this.accountName = newName;
    }

    public void transferMoney(BankAccount toAccount, double amount) throws IllegalArgumentException, IllegalStateException {
        BankAccount fromAccount = this;
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        if (fromAccount.isFrozen || toAccount.isFrozen) {
            throw new IllegalStateException("Cannot transfer money out or into a frozen account");
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid transfer amount.");
        }
        if (amount > fromAccount.balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        fromAccount.balance -= amount;
        toAccount.balance += amount;
        transactions.add(new Transaction(TransactionType.MONEY_TRANSFER,amount,fromAccount,toAccount));
    }

    // Charged fees can go negative if needed
    public void chargeFee(double amount) {
        this.balance -= amount;
        transactions.add(new Transaction(TransactionType.ADMIN_FEE, amount, this, this));
    }

    public void freezeAccount() {
        isFrozen = true;
    }
    public void unfreezeAccount() {
        isFrozen = false;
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
}
