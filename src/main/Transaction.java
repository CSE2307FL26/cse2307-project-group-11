package main;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Transaction {
    private final TransactionType transactionType;
    private final double transactionAmount;
    private final BankAccount fromAccount;
    private final BankAccount toAccount;
    private final LocalDateTime timeOfTransaction;
    private final String reason;

    public Transaction(TransactionType transactionType, double transactionAmount, BankAccount fromAccount,
            BankAccount toAccount, String reason) {
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.reason = reason;
        this.timeOfTransaction = LocalDateTime.now();
    }

    public Transaction(TransactionType transactionType, double transactionAmount, BankAccount fromAccount,
            BankAccount toAccount) { // preserves compatibility with no reason transactions
        this(transactionType, transactionAmount, fromAccount, toAccount, null);
    }

    @Override
    public String toString() {
        String defaultString = formatTime() + " | Type: " + transactionType + "\t| Amount: "
                + formatTransactionAmount();
        if (reason != null && !reason.isBlank()) {
            defaultString += " Reason: " + reason;
        }
        return switch (transactionType) {
            case DEPOSIT, WITHDRAW, ADMIN_FEE -> defaultString;
            case MONEY_TRANSFER -> defaultString + "\t| From: " + fromAccount + "\t| To: " + toAccount;
            default -> defaultString;
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Transaction other) {
            return this.transactionAmount == other.transactionAmount
                    && this.transactionType.equals(other.transactionType)
                    && this.fromAccount.equals(other.fromAccount)
                    && this.toAccount.equals(other.toAccount)
                    && java.util.Objects.equals(this.reason, other.reason)
                    && this.timeOfTransaction.isEqual(other.timeOfTransaction);
        }
        return false;
    }

    public TransactionType transactionType() {
        return transactionType;
    }

    public double transactionAmount() {
        return transactionAmount;
    }

    public String reason() {
        return reason;
    }

    private String formatTime() {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy hh:mm:ss a");
        return dateTimeFormatter.format(timeOfTransaction);
    }

    private String formatTransactionAmount() {
        NumberFormat numberFormatter = NumberFormat.getCurrencyInstance(Locale.US);
        return numberFormatter.format(transactionAmount);
    }
}
