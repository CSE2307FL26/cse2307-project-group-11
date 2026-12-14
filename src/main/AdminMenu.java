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
            return Menu.MenuAction.CONTINUE;
        });
        addOption("Promote User", () -> {
            promoteUserPrompt();
            return Menu.MenuAction.CONTINUE;
        });
        addOption("View all user accounts", () -> {
            viewAllUserAccounts();
            return Menu.MenuAction.CONTINUE;
        });
        addOption("Log out", () -> Menu.MenuAction.ENTER_LOGIN_MENU);
        addOption("Exit the app", () -> Menu.MenuAction.EXIT_APP);
    }

    private void chargeFee() {
        BankAccount targetBankAccount = getBankAccountPrompt();
        double feeAmount = -1;
        while (feeAmount < 0) {
            System.out.print("How much would you like to charge for a fee: ");
            feeAmount = keyboardInput.nextInt();
            keyboardInput.nextLine();
        }
        targetBankAccount.chargeFee(feeAmount);
    }

    private void viewAllUserAccounts() {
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
        UserAccount inputAccount = null;
        while (inputAccount == null) {
            System.out.print("Enter the account name of the desired user: ");
            String userAccountName = keyboardInput.nextLine();
            inputAccount = state.getBank().getAccountByName(userAccountName);
            if (inputAccount == null) {
                System.out.println("User account with input name does not exist. ");
                System.out.println();
            }
        }
        return inputAccount;
    }

    private BankAccount getBankAccountPrompt() {
        UserAccount targetUserAccount = getUserAccountPrompt();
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
            if(selection < 1 || selection > upperSelectionBound) {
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
            System.out.println((i+1) + "Account " + (i+1));
        }
    }
}
