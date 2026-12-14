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

    public Transaction(TransactionType transactionType, double transactionAmount, BankAccount fromAccount,
                       BankAccount toAccount) {
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        timeOfTransaction = LocalDateTime.now();
    }

    @Override
    public String toString() {
        String defaultString =  formatTime() + " | Type: " + transactionType + "\t| Amount: " + formatTransactionAmount();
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
                    && this.timeOfTransaction.isEqual(other.timeOfTransaction);
        }
        return false;
    }

    TransactionType transactionType()
    {
        return transactionType;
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
