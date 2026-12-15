package main;

import java.util.ArrayList;

public class AdminMenu extends Menu {
    public AdminMenu(SharedMenuState state) {
        super(state, "You are in admin mode.");
        configureOptions();
    }

    @Override
    protected void configureOptions() {
        addOption("Charge fee", () -> {
            chargeFee();
            return MenuAction.CONTINUE;
        });
        addOption("Add time based fee", () -> {
            addTimeBasedFee();
            return MenuAction.CONTINUE;
        });
        addOption("Remove time based fee", () -> {
            removeTimeBasedFee();
            return MenuAction.CONTINUE;
        });
        addOption("Promote User", () -> {
            promoteUserPrompt();
            return MenuAction.CONTINUE;
        });
        addOption("Freeze a user's bank account", () -> {
            freezeBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("Unfreeze a user's bank account", () -> {
            unfreezeBankAccount();
            return MenuAction.CONTINUE;
        });
        addOption("View all user bank accounts", () -> {
            viewAllUserBankAccounts();
            return MenuAction.CONTINUE;
        });
        addOption("Log out", () -> MenuAction.ENTER_LOGIN_MENU);
        addOption("Exit the app", () -> MenuAction.EXIT_APP);
    }

    private void unfreezeBankAccount() {
        BankAccount targetAccount = getBankAccountPrompt();
        if(targetAccount == null) {
            return;
        }
        if (!targetAccount.isFrozen()) {
            System.out.println("Target account is already unfrozen");
            return;
        }
        targetAccount.freezeAccount();
        System.out.println("Target account has been unfrozen");
    }

    private void freezeBankAccount() {
        BankAccount targetAccount = getBankAccountPrompt();
        if(targetAccount == null) {
            return;
        }
        if(targetAccount.isFrozen()) {
            System.out.println("Target account is already frozen");
            return;
        }
        targetAccount.freezeAccount();
        System.out.println("Target account has been frozen");
    }

    private void addTimeBasedFee() {
        BankAccount targetBankAccount = getBankAccountPrompt();
        if (targetBankAccount == null) {
            return;
        }

        System.out.print("How much should the fee be: ");
        double feeAmount = keyboardInput.nextDouble();
        System.out.print("How many seconds between fees: ");
        double intervalSeconds = keyboardInput.nextDouble();
        keyboardInput.nextLine();
        System.out.print("Reason for fee: ");
        String reason = keyboardInput.nextLine();

        try {
            if (!Double.isFinite(intervalSeconds) || intervalSeconds <= 0) {
                throw new IllegalArgumentException("Fee interval must be a positive finite number of seconds.");
            }
            new TimeBasedFee(feeAmount, (long) (intervalSeconds * 1000), reason, targetBankAccount);
            System.out.println("Time based fee added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
    }

    private void removeTimeBasedFee() {
        BankAccount targetBankAccount = getBankAccountPrompt();
        if (targetBankAccount == null) {
            return;
        }
        ArrayList<TimeBasedFee> fees = targetBankAccount.getTimeBasedFees();

        if (fees.isEmpty()) {
            System.out.println("This account has no time-based fees.");
            System.out.println();
            return;
        }

        System.out.println("---Time Based Fees---");
        for (int i = 0; i < fees.size(); i++) {
            System.out.println((i + 1) + ": " + fees.get(i));
        }

        System.out.print("Which fee would you like to remove: ");
        int selection = getSelection(fees.size());
        TimeBasedFee fee = fees.get(selection - 1);

        targetBankAccount.removeTimeBasedFee(fee);
        System.out.println("Time based fee removed successfully.");
        System.out.println();
    }

    private void chargeFee() {
        BankAccount targetBankAccount = getBankAccountPrompt();
        if (targetBankAccount == null) {
            return;
        }

        double feeAmount = -1;
        while (feeAmount < 0) {
            System.out.print("How much would you like to charge for a fee: ");
            feeAmount = keyboardInput.nextInt();
            keyboardInput.nextLine();
        }
        keyboardInput.nextLine();
        System.out.print("Reason for fee: ");
        String reason = keyboardInput.nextLine();
        try {
            targetBankAccount.chargeFee(feeAmount, reason);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void viewAllUserBankAccounts() {
        ArrayList<UserAccount> users = state.getBank().getAllAccounts();

        System.out.println("---All User Accounts---");
        for (UserAccount user : users) {
            System.out.println("User: " + user.getUsername());

            ArrayList<BankAccount> bankAccounts = user.getBankAccounts();
            for (int i = 0; i < bankAccounts.size(); i++) {
                BankAccount bankAccount = bankAccounts.get(i);
                System.out.println("  " + (i + 1) + ". " + bankAccount.getAccountName()
                        + " - $" + bankAccount.getBalance());
            }
        }
        System.out.println();
    }

    private void promoteUserPrompt() {
        UserAccount promoteAccount = getUserAccountPrompt();
        state.getLoggedInUser().promoteUser(promoteAccount);
    }

    private UserAccount getUserAccountPrompt() {
        System.out.print("Enter the account name of the desired user: ");
        String userAccountName = keyboardInput.nextLine();
        UserAccount inputAccount = state.getBank().getAccountByName(userAccountName);
        if (inputAccount == null) {
            System.out.println("User account with input name does not exist. ");
        }

        return inputAccount;
    }

    private BankAccount getBankAccountPrompt() {
        UserAccount targetUserAccount = getUserAccountPrompt();
        if (targetUserAccount == null) {
            return null;
        }

        BankAccount targetBankAccount = null;
        while (targetBankAccount == null) {
            System.out.println("Select desired bank account of " + targetUserAccount.getUsername());
            listBankAccounts(targetUserAccount);
            int selection = getSelection(targetUserAccount.getNumberOfBankAccounts());
            targetBankAccount = targetUserAccount.getAccount(selection - 1);
        }

        return targetBankAccount;
    }

    private int getSelection(int upperSelectionBound) {
        int selection = -1;
        while (true) {
            System.out.print("Enter your selection: ");
            selection = keyboardInput.nextInt();
            keyboardInput.nextLine();
            if (selection < 1 || selection > upperSelectionBound) {
                System.out.println("Invalid selection made");
                continue;
            }
            break;
        }

        return selection;
    }

    private void listBankAccounts(UserAccount targetUserAccount) {
        ArrayList<BankAccount> bankAccounts = targetUserAccount.getBankAccounts();
        for (int i = 0; i < bankAccounts.size(); i++) {
            System.out.println("Account " + (i + 1));
        }
    }
}
