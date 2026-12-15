package main;

import java.util.ArrayList;
import java.util.function.LongSupplier;

public class BankAccount {
    private static final long SIMULATED_DAY_MILLIS = 30000;

    private double balance;
    private String accountName;
    private boolean isFrozen;
    private final ArrayList<Transaction> transactions;
    private final ArrayList<Loan> debts;
    private final ArrayList<TimeBasedFee> timeBasedFees;
    private final LongSupplier currentTimeMillis;
    private double dailyWithdrawalLimit;
    private double withdrawnToday;
    private long currentDayStart;

    public BankAccount() {
        this(System::currentTimeMillis);
    }

    public BankAccount(LongSupplier currentTimeMillis) {
        this.balance = 0;
        this.accountName = "Bank Account";
        this.transactions = new ArrayList<>();
        this.isFrozen = false;
        this.debts = new ArrayList<>();
        this.timeBasedFees = new ArrayList<>();
        this.currentTimeMillis = currentTimeMillis == null
                ? System::currentTimeMillis
                : currentTimeMillis;
        this.dailyWithdrawalLimit = Double.POSITIVE_INFINITY;
        this.withdrawnToday = 0;
        this.currentDayStart = this.currentTimeMillis.getAsLong();
    }

    public void deposit(double amount) throws IllegalArgumentException, IllegalStateException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Must enter a positive value");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }

        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, this, this));
    }

    public void withdraw(double amount) throws IllegalArgumentException, IllegalStateException {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Must be a positive number that's at most " + balance);
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        if (amount > getRemainingDailyWithdrawal()) {
            throw new IllegalArgumentException("This would exceed the daily withdrawal limit. You can withdraw $"
                    + getRemainingDailyWithdrawal() + " more today");
        }
        balance -= amount;
        withdrawnToday += amount;
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount, this, this));

    }

    private void updateDay() {
        long now = currentTimeMillis.getAsLong();
        long completedDays = (now - currentDayStart) / SIMULATED_DAY_MILLIS;
        if (completedDays > 0) {
            withdrawnToday = 0;
            currentDayStart += completedDays * SIMULATED_DAY_MILLIS;
        }
    }

    public void setDailyWithdrawalLimit(double limit) throws IllegalArgumentException {
        if (!Double.isFinite(limit) || limit <= 0) {
            throw new IllegalArgumentException("Daily withdrawal limit must be a positive number");
        }
        dailyWithdrawalLimit = limit;
    }

    public double getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public double getRemainingDailyWithdrawal() {
        updateDay();
        return Math.max(0, dailyWithdrawalLimit - withdrawnToday);
    }

    public void loanPayment(Loan loan, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("The payment must be a positive finite number");
        }
        if (loan == null || loan.getAccount() != this) {
            throw new IllegalArgumentException("Loan does not belong to this account.");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        if (amount > loan.getOwed()) {
            amount = loan.getOwed();
        }
        balance -= amount;
        loan.makeLoanPayment(amount);
        if (loan.isPaidOff()) {
            debts.remove(loan);
        }
        transactions.add(new Transaction(TransactionType.LOAN_PAYMENT, amount, this, this));
    }

    public Loan loanBorrow(double principal, double interestRate) throws IllegalArgumentException {
        if (!Double.isFinite(principal) || principal <= 0) {
            throw new IllegalArgumentException("The Principle must be a positive finite number");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        balance += principal;
        Loan newLoan = new Loan(principal, interestRate, this);
        debts.add(newLoan);
        transactions.add(new Transaction(TransactionType.LOAN_BORROW, principal, this, this));
        return newLoan;
    }

    public void renameAccount(String newName) throws IllegalArgumentException, IllegalStateException {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name.");
        }
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }
        this.accountName = newName;
    }

    public void transferMoney(BankAccount toAccount, double amount)
            throws IllegalArgumentException, IllegalStateException {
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
        if (isFrozen) {
            throw new IllegalStateException("This account is frozen");
        }

        fromAccount.balance -= amount;
        toAccount.balance += amount;
        fromAccount.transactions.add(new Transaction(TransactionType.MONEY_TRANSFER, amount, fromAccount, toAccount));
        toAccount.transactions.add(new Transaction(TransactionType.MONEY_TRANSFER, amount, fromAccount, toAccount));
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

    public void freezeAccount() {
        isFrozen = true;
    }

    public void unfreezeAccount() {
        isFrozen = false;
    }

    public double getBalance() {
        updateTimeBasedFees();
        return this.balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        updateTimeBasedFees();
        return transactions;
    }

    public ArrayList<Transaction> getTransactionsByType(TransactionType type) {
        ArrayList<Transaction> filteredTransactions = new ArrayList<>();

        for (Transaction transaction : transactions) {
            if (type == transaction.transactionType()) {
                filteredTransactions.add(transaction);
            }
        }

        return filteredTransactions;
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

    @Override
    public String toString() {
        return accountName;
    }
}
