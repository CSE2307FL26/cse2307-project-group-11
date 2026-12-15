package main;

import java.util.ArrayList;

public class UserAccount {
    private final ArrayList<BankAccount> bankAccounts;
    private final String username;
    private String password;
    private boolean isAdmin;

    public UserAccount(String username, boolean isAdmin) {
        this.username = username;
        this.bankAccounts = new ArrayList<>();
        this.password = "1234";
        this.isAdmin = isAdmin;
        createBankAccount();
    }
    public UserAccount(String username, String password, boolean isAdmin) {
        this.username = username;
        this.bankAccounts = new ArrayList<>();
        this.password = password;
        this.isAdmin = isAdmin;
        createBankAccount();
    }

    public BankAccount createBankAccount() {
        BankAccount newAccount = new BankAccount();
        bankAccounts.add(newAccount);
        newAccount.renameAccount("Bank Account " + bankAccounts.size());
        return newAccount;
    }

    public BankAccount createJointBankAccount(UserAccount otherUser) {
        if (otherUser == null) {
            throw new IllegalArgumentException("User does not exist");
        }
        if (otherUser == this) {
            throw new IllegalArgumentException("Cannot create a joint account with yourself");
        }
        BankAccount jointAccount = createBankAccount();
        otherUser.bankAccounts.add(jointAccount);
        return jointAccount;
    }

    public BankAccount getAccount(int index) {
        if (index < 0 || index > bankAccounts.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + (bankAccounts.size() - 1));
        }
        return bankAccounts.get(index);
    }

    public double calculateTotalBalance() {
        double total = 0;
        for (BankAccount account : bankAccounts) {
            total += account.getBalance();
        }
        return total;
    }
    public void promoteUser(UserAccount other) {
        if (!this.isAdmin) {
            throw new IllegalStateException("Calling user account is not an admin");
        }
        other.isAdmin = true;
    }

    public void deleteAccount(BankAccount selectedAccount) throws IllegalStateException {
        if (bankAccounts.size() == 1) {
            throw new IllegalStateException("A user must have at least one bank account");
        }
        if(selectedAccount.getBalance() > 0) {
            throw new IllegalStateException(selectedAccount + " has money in the account");
        }
        if(selectedAccount.getBalance() < 0) {
            throw new IllegalStateException(selectedAccount + " has outstanding fees");
        }
        if(!selectedAccount.getDebts().isEmpty()) {
            throw new IllegalStateException(selectedAccount + " has outstanding loans");
        }
        bankAccounts.remove(selectedAccount);
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void printBankAccountNames() {
        System.out.println("---Your Bank Accounts---");
        for (int i = 0; i < bankAccounts.size(); i++) {
            System.out.println((i + 1) + ". " + bankAccounts.get(i).getAccountName());
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return username;
    }

    public ArrayList<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void changePassword(String currentPassword, String newPassword) {
        if (!password.equals(currentPassword)) {
            throw new IllegalArgumentException("Incorrect current password.");
        }
        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException("New password cannot be empty.");
        }
        if (password.equals(newPassword)) {
            throw new IllegalArgumentException("New password must be different from the current password.");
        }
        this.password = newPassword;
    }

    public int getNumberOfBankAccounts() {
        return bankAccounts.size();
    }
}