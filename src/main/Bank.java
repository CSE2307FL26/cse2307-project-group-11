package main;

import java.util.ArrayList;

public class Bank {
    private final ArrayList<UserAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
        accounts.add(new UserAccount("Admin 1", true));
    }

    public UserAccount createUserAccount(String accountName) {
        UserAccount newAccount = new UserAccount(accountName);
        if (!checkAccountNameUnique(accountName)) {
            throw new IllegalStateException(accountName + " already exists");
        }
        accounts.add(newAccount);
        return newAccount;
    }

    private boolean checkAccountNameUnique(String accountName) {
        boolean accountNameUnique = true;
        for (UserAccount account : accounts) {
            if (account.getAccountName().equals(accountName)) {
                accountNameUnique = false;
            }
        }
        return accountNameUnique;
    }

    public UserAccount getAccount(int index) {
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
            if (account.getAccountName().equals(accountName)) {
                return account;
            }
        }
        return null;
    }

}
