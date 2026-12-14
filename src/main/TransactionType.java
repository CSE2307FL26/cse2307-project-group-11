package main;

public enum TransactionType {
    WITHDRAW("Withdraw"),
    DEPOSIT("Deposit"),
    ADMIN_FEE("Admin Fee"),
    MONEY_TRANSFER("Money Transfer"),
    LOAN_PAYMENT("Loan Payment"),
    LOAN_BORROW("Loan Borrow");

    private final String name;

    TransactionType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
