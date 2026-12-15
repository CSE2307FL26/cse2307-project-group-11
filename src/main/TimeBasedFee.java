package main;

import java.util.function.LongSupplier;

public class TimeBasedFee {
    private final double amount;
    private final long intervalMillis;
    private final String reason;
    private final BankAccount account;
    private final LongSupplier currentTimeMillis;
    private final long timeStart;
    private long lastInterval;

    // overloaded constructor so that non-test code does not need to worry about passing in currentTimeMillis
    public TimeBasedFee(double amount, long intervalMillis, String reason, BankAccount account) {
        this(amount, intervalMillis, reason, account, System::currentTimeMillis);
    }

    public TimeBasedFee(double amount, long intervalMillis, String reason, BankAccount account,
            LongSupplier currentTimeMillis) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Fee amount must be a positive finite amount.");
        }
        if (intervalMillis <= 0) {
            throw new IllegalArgumentException("Fee interval must be positive.");
        }
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Fee reasoning is required.");
        }
        if (account == null) {
            throw new IllegalArgumentException("A fee must belong to a bank account.");
        }

        this.amount = amount;
        this.intervalMillis = intervalMillis;
        this.reason = reason.trim();
        this.account = account;
        this.currentTimeMillis = currentTimeMillis == null
                ? System::currentTimeMillis
                : currentTimeMillis;
        this.timeStart = this.currentTimeMillis.getAsLong();
        this.lastInterval = timeStart;
        account.addTimeBasedFee(this);
    }

    public void update() {
        long now = currentTimeMillis.getAsLong();
        long completedIntervals = (now - lastInterval) / intervalMillis;
        if (completedIntervals > 0) {
            account.applyTimeBasedFee(amount * completedIntervals, reason);
            lastInterval += completedIntervals * intervalMillis;
        }
    }

    public double getAmount() {
        return amount;
    }

    public long getIntervalMillis() {
        return intervalMillis;
    }

    public String getReason() {
        return reason;
    }

    public BankAccount getAccount() {
        return account;
    }

    @Override
    public String toString() {
        return String.format("$%.2f every %.2f seconds: %s",
                amount, intervalMillis / 1000.0, reason);
    }
}
