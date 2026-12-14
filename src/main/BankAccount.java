package main;

import java.util.ArrayList;

public class BankAccount {

    private double balance;
    private String accountName;
    private final ArrayList<Transaction> transactions;
    private final ArrayList<Loan> debts;
    private final ArrayList<TimeBasedFee> timeBasedFees;

    public BankAccount() {
        this.balance = 0;
        this.accountName = "Bank Account";
        this.transactions = new ArrayList<>();
        this.debts = new ArrayList<>();
        this.timeBasedFees = new ArrayList<>();
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction(TransactionType.DEPOSIT, amount, this, this));
        } else {
            throw new IllegalArgumentException("Must enter a positive value");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction(TransactionType.WITHDRAW, amount, this, this));
        } else {
            throw new IllegalArgumentException("Must be a positive number that's at most " + balance);
        }
    }

    public void loanPayment(Loan loan, double amount) {
        if (loan == null || loan.getAccount() != this) {
            throw new IllegalArgumentException("Loan does not belong to this account.");
        }
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Must be a positive number that's at most " + balance);
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.LOAN_PAYMENT, amount, this, this));
    }

    public void loanBorrow(Loan loan, double amount) throws IllegalArgumentException {
        if (loan == null || loan.getAccount() != this) {
            throw new IllegalArgumentException("Loan does not belong to this account.");
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Must enter a positive value");
        }
        balance += amount;
        if (!debts.contains(loan)) {
            debts.add(loan);
        }
        transactions.add(new Transaction(TransactionType.LOAN_BORROW, amount, this, this));
    }

    public void renameAccount(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name.");
        }
        this.accountName = newName;
    }

    public void transferMoney(BankAccount toAccount, double amount) throws IllegalArgumentException {
        BankAccount fromAccount = this;
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid transfer amount.");
        }

        if (amount > fromAccount.balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        fromAccount.balance -= amount;
        toAccount.balance += amount;
        transactions.add(new Transaction(TransactionType.MONEY_TRANSFER, amount, fromAccount, toAccount));
    }

    // Charged fees can go negative if needed
    public void chargeFee(double amount) {
        chargeFee(amount, null);
    }

    public void chargeFee(double amount, String reason) {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Fee must be a non-negative finite amount.");
        }
        this.balance -= amount;
        transactions.add(new Transaction(TransactionType.ADMIN_FEE, amount, this, this, reason));
    }

    void addTimeBasedFee(TimeBasedFee fee) {
        timeBasedFees.add(fee);
    }

    void applyTimeBasedFee(double amount, String reason) {
        chargeFee(amount, reason);
    }

    public ArrayList<TimeBasedFee> getTimeBasedFees() {
        updateTimeBasedFees();
        return timeBasedFees;
    }

    public void removeTimeBasedFee(TimeBasedFee fee) {
        timeBasedFees.remove(fee);
    }

    public void updateTimeBasedFees() {
        for (TimeBasedFee fee : timeBasedFees) {
            fee.update();
        }
    }

    public double getBalance() {
        updateTimeBasedFees();
        return this.balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        updateTimeBasedFees();
        return transactions;
    }

    public ArrayList<Loan> getDebts() {
        return debts;
    }

    void removeDebt(Loan loan) {
        debts.remove(loan);
    }

    public String getAccountName() {
        return accountName;
    }
}
