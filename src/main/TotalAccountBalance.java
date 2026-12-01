package main;

public class TotalAccountBalance {

    public static double calculateTotalBalance(UserAccount user) {
        double total = 0;

        for (BankAccount account : user.getBankAccounts()) {
            total += account.getBalance();
        }

        return total;
    }
}

