package main;

public class LoginMenu extends Menu {

    public LoginMenu(SharedMenuState state) {
        super(state, "Welcome to the 237 Bank App!");
    }


    @Override
    protected void configureOptions() {
        addOption("Login as user", () -> {
            performLogin();
            return Menu.MenuAction.ENTER_USER_MENU;
        });
        addOption("Login as admin", () -> {
            performAdminLogin();
            return Menu.MenuAction.ENTER_ADMIN_MENU;
        });
        addOption("Create an account", () -> {
            performAccountCreation();
            return Menu.MenuAction.ENTER_USER_MENU;
        });
    }

    private void performAdminLogin() {

    }

    private void performAccountCreation() {

    }

    private void performLogin() {
        UserAccount account = null;
        while(account == null) {
            System.out.print("Enter your account name: ");
            String accountName = keyboardInput.nextLine();
            if (!verifyAccountExists(accountName)) {
                System.out.println("Invalid account name");
                continue;
            }
            account = state.getBank().getAccountByName(accountName);
        }
        System.out.print("Enter your password: ");
        String password = keyboardInput.nextLine();

        state.setLoggedInUser(account);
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
