package main;

import java.util.ArrayList;

public class UserMenu extends Menu {
    private final AdminMenu adminMenu;

    public UserMenu(SharedMenuState state, AdminMenu adminMenu) {
        super(state, "Welcome to the 237 Bank App!");
        this.adminMenu = adminMenu;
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
        addOption("Create an additional bank account", () -> {
            createBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Login as administrator", () -> adminMenu.adminLogin()
                ? MenuAction.ENTER_ADMIN
                : MenuAction.CONTINUE);
        addOption("Display transaction history", () -> {
            printTransactionHistory();
            return MenuAction.CONTINUE;
        });
        addOption("Select bank account", () -> {
            selectBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Exit the app", () -> MenuAction.EXIT_APP);
    }

    private void retrieveBalance() {
        System.out.println("You have: $" + state.getSelectedBankAccount().getBalance() + " in your account.");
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

    private void selectBankAccount() {
        int accountIndex = -1;
        int accountCount = state.getUserAccount().getBankAccounts().size();
        if (accountCount == 0) {
            System.out.println("You do not have any active bank accounts. ");
            return;
        }
        while (accountIndex < 0 || accountIndex >= state.getUserAccount().getBankAccounts().size()) {
            System.out.print("Enter the account number to select: ");
            accountIndex = keyboardInput.nextInt();
            if (accountIndex >= state.getUserAccount().getBankAccounts().size()) {
                System.out.println("Invalid account number, you only have " + accountCount + " bank accounts. ");
            }
        }
        state.setSelectedBankAccount(state.getUserAccount().getBankAccounts().get(accountIndex));
        System.out.println("Successfully selected account " + accountIndex);
    }

    private void createBankAccount() {
        state.getUserAccount().createBankAccount();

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

}
