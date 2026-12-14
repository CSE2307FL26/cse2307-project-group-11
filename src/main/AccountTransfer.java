package main;

public class AccountTransfer {

    public static void transferMoney(BankAccount fromAccount,
                                     BankAccount toAccount,
                                     double amount) {
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account.");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Invalid transfer amount.");
        }

        if (amount > fromAccount.getBalance()) {
            throw new IllegalArgumentException(
                    "Insufficient balance.");
        }

        fromAccount.withdraw(amount, "transfer_out");
        toAccount.deposit(amount, "transfer_in");
    }
}