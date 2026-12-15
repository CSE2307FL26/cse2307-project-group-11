package main;

import java.util.ArrayList;

public class UserMenu extends Menu {
    public UserMenu(SharedMenuState state) {
        super(state, "Welcome to the 237 Bank App!");
        configureOptions();
    }

    @Override
    public MenuAction runMenu() {
        BankAccount account = state.getSelectedBankAccount();
        System.out.println();
        System.out.println("Logged in as: " + state.getLoggedInUser().getUsername());
        if (account != null) {
            System.out.println("Selected account: " + account.getAccountName());
        }
        return super.runMenu();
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
        addOption("Set daily withdrawal limit", () -> {
            setDailyWithdrawalLimit();
            return MenuAction.CONTINUE;
        });
        addOption("Freeze selected bank account", () -> {
            freezeSelectedBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Unfreeze selected bank account", () -> {
            unfreezeSelectedBankAccount();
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
        addOption("Create a joint bank account", () -> {
            createJointBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Delete a bank account", () -> {
            deleteBankAccount();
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
        addOption("View transaction history", () -> {
            viewTransactionHistory();
            return MenuAction.CONTINUE;
        });
        addOption("View debts", () -> {
            printDebts();
            return MenuAction.CONTINUE;
        });
        addOption("Take out a loan", () -> {
            takeOutLoan();
            return MenuAction.CONTINUE;
        });
        addOption("Pay off a loan", () -> {
            payOffLoan();
            return MenuAction.CONTINUE;
        });
        addOption("Change password", () -> {
            changePassword();
            return MenuAction.CONTINUE;
        });
        addOption("Change selected bank account", () -> {
            changeSelectedBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Log out", () -> MenuAction.ENTER_LOGIN_MENU);
        addOption("Exit the app", () -> MenuAction.EXIT_APP);
    }

    private void changeSelectedBankAccount() {
        BankAccount bankAccount = getBankAccountFromKeyboard();
        if(bankAccount == null) {
            return;
        }
        state.setSelectedBankAccount(bankAccount);
    }

    private void viewTransactionHistory() {
        System.out.println("--- Transaction History ---");
        System.out.println("1. View history for selected account");
        System.out.println("2. View history for all accounts");
        System.out.println("3. Filter transaction history");
        System.out.println("4. Return to main menu");

        int selection = -1;

        while (selection < 1 || selection > 4) {
            System.out.print("Please make a selection: ");
            selection = keyboardInput.nextInt();
            keyboardInput.nextLine();

            if (selection < 1 || selection > 4) {
                System.out.println("Invalid selection. Please enter a number between 1 and 4.");
            }
        }

        if (selection == 1) {
            printTransactionHistoryOfSingleAccount(state.getSelectedBankAccount());
        } else if (selection == 2) {
            printTransactionHistoryOfAllAccounts();
        } else if (selection == 3) {
            filterTransactionHistory();
        }
    }

    private void printTransactionHistoryOfAllAccounts() {
        ArrayList<BankAccount> bankAccounts = state.getLoggedInUser().getBankAccounts();
        for (BankAccount account : bankAccounts) {
            printTransactionHistoryOfSingleAccount(account);
        }
    }

    private void retrieveBalance() {
        System.out.println("You have: $" + state.getSelectedBankAccount().getBalance() + " in your account.");
    }

    private void retrieveTotalBalance() {
        double totalBalance = state.getLoggedInUser().calculateTotalBalance();
        System.out.println("You have: $" + totalBalance + " in all your accounts.");
    }

    private void performDeposit() {
        System.out.print("How much would you like to deposit: ");
        double depositAmount = keyboardInput.nextDouble();
        try {
            state.getSelectedBankAccount().deposit(depositAmount);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private void performWithdraw() {
        System.out.print("How much would you like to withdraw: ");
        double withdrawAmount = keyboardInput.nextDouble();
        try {
            state.getSelectedBankAccount().withdraw(withdrawAmount);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private void setDailyWithdrawalLimit() {
        BankAccount account = state.getSelectedBankAccount();
        System.out.print("Enter a daily withdrawal limit for " + account.getAccountName() + ": ");
        double limit = keyboardInput.nextDouble();
        keyboardInput.nextLine();
        try {
            account.setDailyWithdrawalLimit(limit);
            System.out.println("Daily withdrawal limit set to $" + limit);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void freezeSelectedBankAccount() {
        BankAccount account = state.getSelectedBankAccount();
        account.freezeAccount();
        System.out.println(account.getAccountName() + " has been frozen.");
        System.out.println();
    }

    private void unfreezeSelectedBankAccount() {
        BankAccount account = state.getSelectedBankAccount();
        account.unfreezeAccount();
        System.out.println(account.getAccountName() + " has been unfrozen.");
        System.out.println();
    }

    private void deleteBankAccount() {
        UserAccount user = state.getLoggedInUser();
        BankAccount targetAccount = getBankAccountFromKeyboard();
        if (targetAccount == null) {
            return;
        }
        if (targetAccount == state.getSelectedBankAccount()) {
            System.out.println("Please change bank accounts before deleting");
            return;
        }
        try {
            user.deleteAccount(targetAccount);
        } catch (IndexOutOfBoundsException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private void createBankAccount() {
        BankAccount newAccount = state.getLoggedInUser().createBankAccount();
        state.setSelectedBankAccount(newAccount);
        System.out.println("New account created successfully!");
        System.out.println("Total accounts: " + state.getLoggedInUser().getNumberOfBankAccounts());
        System.out.println();
    }

    private void createJointBankAccount() {
        System.out.print("Enter the username to share the account with: ");
        String otherUsername = keyboardInput.nextLine();
        UserAccount otherUser = state.getBank().getAccountByName(otherUsername);
        try {
            BankAccount jointAccount = state.getLoggedInUser().createJointBankAccount(otherUser);
            state.setSelectedBankAccount(jointAccount);
            System.out.println("Joint account created with " + otherUsername + ".");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void printTransactionHistoryOfSingleAccount(BankAccount account) {
        ArrayList<Transaction> transactions = account.getTransactionHistory();
        System.out.println("---Transaction History for " + account + "---");
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        System.out.println();
    }

    private void filterTransactionHistory() {
        BankAccount account = selectAccountForHistory();

        if (account == null) {
            return;
        }

        System.out.println("---Filter Transaction History---");
        int i = 1;
        for (TransactionType type : TransactionType.values()) {
            System.out.println(i + ". " + type);
            i++;
        }

        int selected = getSelection(TransactionType.values().length);
        if (selected < 1 || selected > TransactionType.values().length) {
            System.out.println(
                    "Invalid Choice. Enter a value in range " + 1 + " through " + TransactionType.values().length);
            return;
        }

        ArrayList<Transaction> transactions = account.getTransactionsByType(TransactionType.values()[selected - 1]);

        System.out.println("---Filtered Transaction History: "
                + account.getAccountName() + " (Account "
                + (state.getLoggedInUser().getBankAccounts()
                        .indexOf(account) + 1)
                + ")---");

        if (transactions.isEmpty()) {
            System.out.println("No matching transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private BankAccount selectAccountForHistory() {
        ArrayList<BankAccount> accounts = state.getLoggedInUser().getBankAccounts();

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
        state.getLoggedInUser().printBankAccountNames();
        System.out.println("Which account would you like to rename? ");
        BankAccount account = getBankAccountFromKeyboard();
        if (account == null) {
            return;
        }
        System.out.println("Current account name: " + account.getAccountName());
        System.out.print("Enter a new account name: ");
        String newName = keyboardInput.nextLine();
        try {
            account.renameAccount(newName);
            System.out.println("Account renamed to: " + newName);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private BankAccount getBankAccountFromKeyboard() throws IndexOutOfBoundsException {
        UserAccount user = state.getLoggedInUser();
        user.printBankAccountNames();
        BankAccount account = null;
        while (account == null) {
            System.out.print("Enter your selection (or 'q' to quit): ");
            String userInput = keyboardInput.nextLine();
            if (userInput.equalsIgnoreCase("q")) {
                return null;
            }
            int selection;
            try {
                selection = Integer.parseInt(userInput);
            } catch (NumberFormatException _) {
                System.out.println("Invalid selection");
                continue;
            }
            if (selection < 1 || selection > user.getNumberOfBankAccounts()) {
                System.out.println("Make a selection between 1 and " + user.getNumberOfBankAccounts());
                System.out.println();
                continue;
            }
            account = user.getAccount(selection - 1);
        }
        return account;
    }

    private void printDebts() {
        ArrayList<BankAccount> accounts = state.getLoggedInUser().getBankAccounts();
        boolean hasDebts = false;

        for (BankAccount account : accounts) {
            ArrayList<Loan> debts = account.getDebts();
            if (!debts.isEmpty()) {
                hasDebts = true;
                System.out.println("Account: " + account.getAccountName());
                for (int i = 0; i < debts.size(); i++) {
                    Loan loan = debts.get(i);
                    System.out.println((i + 1) + ": " + loan);
                }
            }
        }

        if (!hasDebts) {
            System.out.println("You have no debts.");
        }
        System.out.println();
    }

    private void takeOutLoan() {
        BankAccount account = state.getSelectedBankAccount();
        System.out.print("How much would you like to borrow: ");
        double principal = keyboardInput.nextDouble();
        System.out.print("What is the monthly interest rate (percent): ");
        double interestRate = keyboardInput.nextDouble();

        try {
            account.loanBorrow(principal, interestRate);
            System.out.println("Loan created successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void payOffLoan() {
        BankAccount account = state.getSelectedBankAccount();
        ArrayList<Loan> debts = account.getDebts();

        if (debts.isEmpty()) {
            System.out.println("This account has no debts.");
            return;
        }

        System.out.println("---Your Loans---");
        for (int i = 0; i < debts.size(); i++) {
            Loan loan = debts.get(i);
            System.out.println((i + 1) + ". " + loan);
        }

        System.out.print("Which loan would you like to pay: ");
        int selection = keyboardInput.nextInt();
        if (selection < 1 || selection > debts.size()) {
            System.out.println("Invalid loan selection.");
            return;
        }

        System.out.print("How much would you like to pay: ");
        double amount = keyboardInput.nextDouble();

        try {
            Loan loan = debts.get(selection - 1);
            account.loanPayment(loan, amount);
            System.out.println("Payment completed successfully!");
            if (!debts.contains(loan)) {
                System.out.println("Loan has been paid off fully");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void transferMoney() {
        ArrayList<BankAccount> accounts = state.getLoggedInUser().getBankAccounts();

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
            accounts.get(from - 1).transferMoney(accounts.get(to - 1), amount);
            System.out.println("Transfer completed successfully!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void changePassword() {
        UserAccount account = state.getLoggedInUser();

        System.out.println("---Change Password---");

        System.out.print("Enter current password: ");
        String currentPassword = keyboardInput.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = keyboardInput.nextLine();

        System.out.print("Confirm new password: ");
        String confirmPassword = keyboardInput.nextLine();

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Passwords do not match.");
            return;
        }

        try {
            account.changePassword(currentPassword, newPassword);
            System.out.println("Password changed successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
    }
}
