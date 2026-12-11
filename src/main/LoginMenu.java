package main;

public class LoginMenu extends Menu {

    public LoginMenu(SharedMenuState state) {
        super(state, "Welcome to the 237 Bank App!");
    }


    @Override
    protected void configureOptions() {
        addOption("Login as user", this::performUserLogin);
        addOption("Login as admin", this::performAdminLogin);
        addOption("Create an account", () -> {
            performAccountCreation();
            return MenuAction.ENTER_USER_MENU;
        });
    }

    private MenuAction performUserLogin() {
        UserAccount account = performLogin();
        if (account == null) {
            return MenuAction.ENTER_LOGIN_MENU;
        }
        state.setLoggedInUser(account);
        return MenuAction.ENTER_USER_MENU;
    }

    private MenuAction performAdminLogin() {
        UserAccount account = performLogin();
        if (account == null) {
            return MenuAction.ENTER_LOGIN_MENU;
        }
        if (!account.isAdmin()) {
            System.out.println(account.getAccountName() + " is not an admin");
            System.out.println();
            return MenuAction.ENTER_LOGIN_MENU;
        }
        state.setLoggedInUser(account);
        return MenuAction.ENTER_ADMIN_MENU;
    }

    private void performAccountCreation() {
        
    }

    private UserAccount performLogin() {
        UserAccount account = null;
        while(account == null) {
            System.out.print("Enter your username (or 'q' to quit): ");
            String username = keyboardInput.nextLine();
            if(username.equalsIgnoreCase("q")) {
                return null;
            }
            System.out.print("Enter your password: ");
            String password = keyboardInput.nextLine();
            if(!(verifyAccountExists(username) && verifyAccountPassword(username, password))) {
                System.out.println("Incorrect username or password");
                System.out.println();
                continue;
            }

            account = state.getBank().getAccountByName(username);
        }
        return account;
    }

    private boolean verifyAccountPassword(String accountName, String submittedPassword) {
        UserAccount account = state.getBank().getAccountByName(accountName);
        String realPassword = account.getPassword();
        return submittedPassword.equals(realPassword);
    }

    private boolean verifyAccountExists(String accountName) {
        for (UserAccount account : state.getBank().getAllAccounts()) {
            if (account.getAccountName().equals(accountName)) {
                return true;
            }
        }
        return false;
    }
}
