package main;

public class RenameAccount {
    public static void renameAccount(BankAccount account, String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Invalid account name.");
        }
        account.setAccountName(newName);
    }
}