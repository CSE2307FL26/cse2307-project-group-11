package main;

import java.util.ArrayList;

public class Bank {
    private final ArrayList<UserAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
        createInitialAdminAccount();
    }

    private void createInitialAdminAccount() throws IllegalArgumentException{
        UserAccount account = new UserAccount("root","root",true);
        accounts.add(account);
    }

    public UserAccount createUserAccount(String accountName) {
        UserAccount newAccount = new UserAccount(accountName, false);
        if (checkAccountNameNotUnique(accountName)) {
            throw new IllegalArgumentException(accountName + " already exists");
        }
        accounts.add(newAccount);
        return newAccount;
    }

    public UserAccount createUserAccount(String accountName, String password) throws IllegalArgumentException {
        UserAccount newAccount = new UserAccount(accountName, password, false);
        if (checkAccountNameNotUnique(accountName)) {
            throw new IllegalArgumentException(accountName + " already exists");
        }
        accounts.add(newAccount);
        return newAccount;
    }

    private boolean checkAccountNameNotUnique(String accountName) {
        boolean accountNameUnique = true;
        for (UserAccount account : accounts) {
            if (account.getUsername().equals(accountName)) {
                accountNameUnique = false;
                break;
            }
        }
        return !accountNameUnique;
    }

    public UserAccount getAccount(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index > accounts.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + (accounts.size() - 1));
        }
        return accounts.get(index);
    }

    public ArrayList<UserAccount> getAllAccounts() {
        return accounts;
    }

    public int getAccountCount() {
        return accounts.size();
    }

    public UserAccount getAccountByName(String accountName) {
        for (UserAccount account : accounts) {
            if (account.getUsername().equals(accountName)) {
                return account;
            }
        }
        return null;
    }

}
