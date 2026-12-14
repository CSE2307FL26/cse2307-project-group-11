package main;

public record Transaction(TransactionType transactionType, double transactionAmount, BankAccount fromAccount,
                          BankAccount toAccount, String reason) {

    public Transaction(TransactionType transactionType, double transactionAmount, BankAccount fromAccount,
                       BankAccount toAccount) { // preserves compatibility with no reason transactions
        this(transactionType, transactionAmount, fromAccount, toAccount, null);
    }

    @Override
    public String toString() {
        String defaultString = "Type: " + transactionType + " Amount: " + transactionAmount;
        if (reason != null && !reason.isBlank()) {
            defaultString += " Reason: " + reason;
        }
        return switch (transactionType) {
            case DEPOSIT, WITHDRAW, ADMIN_FEE, LOAN_PAYMENT, LOAN_BORROW -> defaultString;
            case MONEY_TRANSFER -> defaultString + " From: " + fromAccount + " To: " + toAccount;
        };
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Transaction other) {
            return this.transactionAmount == other.transactionAmount
                    && this.transactionType.equals(other.transactionType)
                    && this.fromAccount.equals(other.fromAccount)
                    && this.toAccount.equals(other.toAccount)
                    && java.util.Objects.equals(this.reason, other.reason);
        }
        return false;
    }
}
