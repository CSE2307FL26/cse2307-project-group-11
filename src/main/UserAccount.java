package main;

import java.util.ArrayList;

public class UserAccount {
    private final ArrayList<BankAccount> bankAccounts;
    private final String accountName;
    private String password;
    private boolean isAdmin;

    public UserAccount(String accountName, boolean isAdmin) {
        this.accountName = accountName;
        this.bankAccounts = new ArrayList<>();
        this.password = "1234";
        this.isAdmin = isAdmin;
        createBankAccount();
    }

    public void createBankAccount() {
        BankAccount newAccount = new BankAccount();
        bankAccounts.add(newAccount);
    }

    public BankAccount getAccount(int index) {
        if (index < 0 || index > bankAccounts.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + (bankAccounts.size() - 1));
        }
        return bankAccounts.get(index);
    }

    public void promoteUser(UserAccount other) {
        if (!this.isAdmin) {
            throw new IllegalStateException("Calling user account is not an admin");
        }
        other.isAdmin = true;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public ArrayList<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getPassword() {
        return password;
    }

    public int getNumberOfBankAccounts() {
        return bankAccounts.size();
    }
}