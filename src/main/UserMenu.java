package main;

import java.util.ArrayList;

public class UserMenu extends Menu {

    public UserMenu(SharedMenuState state) {
        super(state, "Welcome to the 237 Bank App!");
        configureOptions();
    }

    @Override
    protected void configureOptions() {
        addOption("Make a deposit", () -> {
            performDeposit();
            return MenuAction.CONTINUE;
        });
        addOption("Make a withdrawal", () -> {
            performWithdraw();
            return MenuAction.CONTINUE;
        });
        addOption("Get Balance", () -> {
            retrieveBalance();
            return MenuAction.CONTINUE;
        });
        addOption("Get Total Balance", () -> {
            retrieveTotalBalance();
            return MenuAction.CONTINUE;
});
        addOption("Create an additional bank account", () -> {
            createBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Rename bank account", () -> {
            renameBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Display transaction history", () -> {
            printTransactionHistory();
            return MenuAction.CONTINUE;
        });
        addOption("Log out", () -> MenuAction.ENTER_LOGIN_MENU);
        addOption("Exit the app", () -> MenuAction.EXIT_APP);
    }

    private void retrieveBalance() {
        System.out.println("You have: $" + state.getSelectedBankAccount().getBalance() + " in your account.");
    }

    private void retrieveTotalBalance() {
        double totalBalance = state.getLoggedInUser().calculateTotalBalance();
        System.out.println("You have: $" + totalBalance + " in all your accounts.");
    }

    private void performDeposit() {
        double depositAmount = -1;
        while (depositAmount < 0) {
            System.out.print("How much would you like to deposit: ");
            depositAmount = keyboardInput.nextInt();
        }
        state.getSelectedBankAccount().deposit(depositAmount);
    }

    private void performWithdraw() {
        double withdrawAmount = -1;
        while (withdrawAmount <= 0) {
            System.out.print("How much would you like to withdraw: ");
            withdrawAmount = keyboardInput.nextDouble();
        }

        try {
            state.getSelectedBankAccount().withdraw(withdrawAmount);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    private void createBankAccount() {
        state.getLoggedInUser().createBankAccount();

        System.out.println("New account created successfully!");
        System.out.println("Total accounts: " + state.getBank().getAccountCount());
    }

    private void printTransactionHistory() {
        ArrayList<Transaction> transactions = state.getSelectedBankAccount().getTransactionHistory();
        System.out.println("---Transaction History---");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private void renameBankAccount() {
        BankAccount account = getBankAccountFromKeyboard();
        System.out.println("Current account name: " + account.getAccountName());
        System.out.print("Enter a new account name: ");
        String newName = keyboardInput.nextLine();
        try {
            account.renameAccount(newName);
            System.out.println("Account renamed to: " + newName);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private BankAccount getBankAccountFromKeyboard() throws IndexOutOfBoundsException{
        UserAccount user = state.getLoggedInUser();
        user.printBankAccountNames();
        BankAccount account = null;
        while (account == null) {
            System.out.print("Which account would you like to rename? ");
            int selection = keyboardInput.nextInt();
            keyboardInput.nextLine();
            if (selection < 1 || selection > user.getNumberOfBankAccounts()) {
                System.out.println("Make a selection between 1 and " + user.getNumberOfBankAccounts());
                System.out.println();
                continue;
            }
            account = user.getAccount(selection - 1);
        }
        return account;
    }

}
