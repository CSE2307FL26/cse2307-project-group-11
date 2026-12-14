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
        addOption("Transfer money between accounts", () -> {
            transferMoney();
            return MenuAction.CONTINUE;
        });
        addOption("Login as administrator", () -> adminMenu.adminLogin()
                ? MenuAction.ENTER_ADMIN
                : MenuAction.CONTINUE);
        addOption("Display transaction history", () -> {
            printTransactionHistory();
            return MenuAction.CONTINUE;
        });
        addOption("Filter transaction history", () -> {
            filterTransactionHistory();
            return MenuAction.CONTINUE;
        });
        addOption("Exit the app", () -> MenuAction.EXIT_APP);
    }

    private void retrieveBalance() {
        System.out.println("You have: $" + state.getSelectedBankAccount().getBalance() + " in your account.");
    }

    private void retrieveTotalBalance() {
        double totalBalance = TotalAccountBalance.calculateTotalBalance(state.getUserAccount());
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
        state.getUserAccount().createBankAccount();

        System.out.println("New account created successfully!");
        System.out.println("Total accounts: " + state.getBank().getAccountCount());
    }

    private void printTransactionHistory() {
        BankAccount account = selectAccountForHistory();

        if (account == null) {
            return;
        }

        ArrayList<Transaction> transactions =
                account.getTransactionHistory();

        System.out.println("---Transaction History: "
                + account.getAccountName() + " (Account "
                + (state.getUserAccount().getBankAccounts()
                .indexOf(account) + 1) + ")---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private void filterTransactionHistory() {
        BankAccount account = selectAccountForHistory();

        if (account == null) {
            return;
        }

        System.out.println("---Filter Transaction History---");
        System.out.println("1. Deposits");
        System.out.println("2. Withdrawals");
        System.out.println("3. Outgoing transfers");
        System.out.println("4. Incoming transfers");
        System.out.println("5. Return to main menu");

        System.out.print("Please make a selection: ");
        int selection = keyboardInput.nextInt();

        String type;

        if (selection == 1) {
            type = "deposit";
        } else if (selection == 2) {
            type = "withdrawal";
        } else if (selection == 3) {
            type = "transfer_out";
        } else if (selection == 4) {
            type = "transfer_in";
        } else if (selection == 5) {
            return;
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        ArrayList<Transaction> transactions =
                account.getTransactionsByType(type);

        System.out.println("---Filtered Transaction History: "
                + account.getAccountName() + " (Account "
                + (state.getUserAccount().getBankAccounts()
                .indexOf(account) + 1) + ")---");

        if (transactions.isEmpty()) {
            System.out.println("No matching transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private BankAccount selectAccountForHistory() {
        ArrayList<BankAccount> accounts =
                state.getUserAccount().getBankAccounts();

        System.out.println("---Your Bank Accounts---");

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". "
                    + accounts.get(i).getAccountName()
                    + " - $" + accounts.get(i).getBalance());
        }

        System.out.println((accounts.size() + 1) + ". Return to main menu");
        System.out.print("Which account would you like to view? ");

        int selection = keyboardInput.nextInt();

        if (selection == accounts.size() + 1) {
            return null;
        }

        if (selection < 1 || selection > accounts.size()) {
            System.out.println("Invalid account selection.");
            return null;
        }

        return accounts.get(selection - 1);
    }

    private void renameBankAccount() {
        ArrayList<BankAccount> accounts = state.getUserAccount().getBankAccounts();

        System.out.println("---Your Bank Accounts---");

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". " + accounts.get(i).getAccountName());
        }

        System.out.print("Which account would you like to rename? ");
        int selection = keyboardInput.nextInt();
        keyboardInput.nextLine();
        if (selection < 1 || selection > accounts.size()) {
            System.out.println("Invalid account selection.");
            return;
        }

        BankAccount account = accounts.get(selection - 1);
        System.out.println("Current account name: " + account.getAccountName());
        System.out.print("Enter a new account name: ");
        String newName = keyboardInput.nextLine();

        try {
            RenameAccount.renameAccount(account, newName);
            System.out.println("Account renamed to: " + account.getAccountName());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid account name.");
        }
    }

    private void transferMoney() {
        ArrayList<BankAccount> accounts = state.getUserAccount().getBankAccounts();

        if (accounts.size() < 2) {
            System.out.println("You need at least two bank accounts to transfer money.");
            return;
        }

        System.out.println("---Your Bank Accounts---");

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". " + accounts.get(i).getAccountName()
                    + " - $" + accounts.get(i).getBalance());
        }

        System.out.print("Which account would you like to transfer from? ");
        int from = keyboardInput.nextInt();

        System.out.print("Which account would you like to transfer to? ");
        int to = keyboardInput.nextInt();

        if (from < 1 || from > accounts.size()
                || to < 1 || to > accounts.size()) {
            System.out.println("Invalid account selection.");
            return;
        }

        System.out.print("How much would you like to transfer? ");
        double amount = keyboardInput.nextDouble();

        try {
            AccountTransfer.transferMoney(accounts.get(from - 1),
                    accounts.get(to - 1), amount);
            System.out.println("Transfer completed successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
