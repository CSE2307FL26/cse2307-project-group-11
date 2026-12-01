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
        addOption("List your active bank accounts", () -> {
                    listBankAccounts();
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
            addOption("Select bank account", () -> {
                selectBankAccount();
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

    private void listBankAccounts() {
        System.out.println("---Your Active Bank accounts---");

        for (int accountIndex = 0; accountIndex < state.getUserAccount().getBankAccounts().size(); accountIndex++) {
            BankAccount bankAccount = state.getUserAccount().getBankAccounts().get(accountIndex);
            if (bankAccount == state.getSelectedBankAccount()) {
                System.out.print("(selected) ");
            }
            System.out.println("#" + accountIndex + ": ");
            System.out.println(bankAccount);
        }
    }

    private void printTransactionHistory() {
        ArrayList<Transaction> transactions = state.getSelectedBankAccount().getTransactionHistory();
        System.out.println("---Transaction History---");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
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
