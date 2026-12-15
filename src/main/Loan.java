package main;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.function.LongSupplier;

public class Loan {
    private static final long SIMULATED_MONTH_MILLIS = 30_000;

    private final long timeStart;
    private long lastInterval;

    private final double monthlyInterestRatePercent;
    private double owed;
    private final BankAccount account;
    private final LongSupplier currentTimeMillis;

    public Loan(double principal, double monthlyInterestRatePercent, BankAccount account,
                LongSupplier currentTimeMillis) {
        if (!Double.isFinite(principal) || principal <= 0) {
            throw new IllegalArgumentException("Principal must be a positive finite amount.");
        }
        if (!Double.isFinite(monthlyInterestRatePercent) || monthlyInterestRatePercent < 0) {
            throw new IllegalArgumentException("Monthly interest rate must be a non-negative finite percentage.");
        }
        if (account == null) {
            throw new IllegalArgumentException("A loan must belong to a bank account.");
        }

        this.owed = principal;
        this.monthlyInterestRatePercent = monthlyInterestRatePercent;
        this.account = account;
        this.currentTimeMillis = currentTimeMillis == null
                ? System::currentTimeMillis
                : currentTimeMillis;
        this.timeStart = this.currentTimeMillis.getAsLong();
        this.lastInterval = timeStart;
    }

    public Loan(double principal, double monthlyInterestRatePercent, BankAccount account) {
        this(principal, monthlyInterestRatePercent, account, System::currentTimeMillis);
    }

    private void updateOwed() throws IllegalStateException {
        long now = currentTimeMillis.getAsLong();
        long completedIntervals = (now - lastInterval) / SIMULATED_MONTH_MILLIS;
        if (completedIntervals > 0) {
            double updatedOwed = owed * Math.pow(1 + monthlyInterestRatePercent / 100.0, completedIntervals);
            if (!Double.isFinite(updatedOwed)) {
                throw new IllegalStateException("Loan balance exceeds the supported amount.");
            }
            owed = updatedOwed;
            lastInterval += completedIntervals * SIMULATED_MONTH_MILLIS;
        }
    }

    public double getOwed() {
        updateOwed();
        return owed;
    }

    public BankAccount getAccount() {
        return account;
    }

    public double getMonthlyInterestRate() {
        return monthlyInterestRatePercent;
    }

    public boolean isPaidOff() {
        return getOwed() <= 0;
    }

    @Override
    public String toString() {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
        return currencyFormatter.format(getOwed())
                + " owed at " + String.format("%.2f", monthlyInterestRatePercent)
                + "% monthly interest";
    }

    // used to pay off a loan, returns true if successfully paid in full
    public void makeLoanPayment(double amount) throws IllegalArgumentException {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Payment must be a positive finite amount.");
        }

        updateOwed();
        if (owed <= 0) {
            return;
        }

        owed -= amount;
        if (owed < 0.01) {
            owed = 0;
        }
    }
}