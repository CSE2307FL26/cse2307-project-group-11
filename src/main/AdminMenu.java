package main;

import java.util.ArrayList;

public class AdminMenu extends Menu {
    private static final String ADMIN_PASSWORD = "adminadmin"; // TODO: perhaps add real security
    private static final String QUIT_STRING = "q";
    private static final int LOGIN_SUCCESS = 0;
    private static final int LOGIN_QUIT = 1;
    private static final int LOGIN_FAIL = 2;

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
        addOption("Log out", () -> Menu.MenuAction.ENTER_LOGIN_MENU);
        addOption("Exit the app", () -> Menu.MenuAction.EXIT_APP);
    }

    boolean adminLogin() {
        int loginStatus = loginPrompt();
        if (loginStatus == LOGIN_SUCCESS) {
            System.out.println("Admin login successful, entering admin mode");
            return true;
        } else {
            System.out.println("Admin login prompt exited");
            return false;
        }
    }

    private int loginPrompt() {
        System.out.println("Enter admin password, or type \"" + QUIT_STRING + "\" to quit: ");
        String enteredPassword = "";
        while (!enteredPassword.equals(ADMIN_PASSWORD) && !enteredPassword.equals(QUIT_STRING)) {
            enteredPassword = keyboardInput.nextLine();
            if (enteredPassword.equals(ADMIN_PASSWORD)) {
                return LOGIN_SUCCESS;
            } else if (enteredPassword.equals(QUIT_STRING)) {
                return LOGIN_QUIT;
            } else {
                System.out.println("Incorrect admin password. Try again or type \"" + QUIT_STRING + "\" to quit: ");
            }
        }
        return LOGIN_FAIL;
    }

    private void exitAdminMode() {
        System.out.println("Exited admin mode. ");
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
            System.out.println("Select desired bank account of " + targetUserAccount.getAccountName());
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
