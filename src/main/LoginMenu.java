package main;

public class LoginMenu extends Menu {

    public LoginMenu(SharedMenuState state) {
        super(state, "Welcome to the 237 Bank App!");
        configureOptions();
    }


    @Override
    protected void configureOptions() {
        addOption("Login as user", this::performUserLogin);
        addOption("Login as admin", this::performAdminLogin);
        addOption("Create an account", this::performAccountCreation);
        addOption("Exit app", () -> MenuAction.EXIT_APP);
    }

    private MenuAction performUserLogin() {
        UserAccount account = performLogin();
        if (account == null) {
            return MenuAction.CONTINUE;
        }
        state.setLoggedInUser(account);
        state.setSelectedBankAccount(account.getAccount(0)); // TODO: add way to choose different bank accounts
        return MenuAction.ENTER_USER_MENU;
    }

    private MenuAction performAdminLogin() {
        UserAccount account = performLogin();
        if (account == null) {
            return MenuAction.CONTINUE;
        }
        if (!account.isAdmin()) {
            System.out.println(account.getUsername() + " is not an admin");
            System.out.println();
            return MenuAction.CONTINUE;
        }
        state.setLoggedInUser(account);
        return MenuAction.ENTER_ADMIN_MENU;
    }

    private MenuAction performAccountCreation() {
        UserAccount account = null;
        while (account == null) {
            System.out.print("Enter username for the new account (or 'q' to quit'): ");
            String username = keyboardInput.nextLine();
            if(username.equalsIgnoreCase("q")) {
                return MenuAction.CONTINUE;
            }
            System.out.print("Password: ");
            String password = keyboardInput.nextLine();

            try {
                account = state.getBank().createUserAccount(username,password);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        state.setLoggedInUser(account);
        state.setSelectedBankAccount(account.getAccount(0)); // TODO: add way to choose different bank accounts
        return MenuAction.ENTER_USER_MENU;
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
            if (account.getUsername().equals(accountName)) {
                return true;
            }
        }
        return false;
    }
}
