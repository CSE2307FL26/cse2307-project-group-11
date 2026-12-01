package test;

import main.BankAccount;
import main.RenameAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RenameAccountTest {
    @Test
    public void testDefaultAccountName() {
        BankAccount account = new BankAccount();
        assertEquals("Bank Account", account.getAccountName());
    }

    @Test
    public void testRenameAccount() {
        BankAccount account = new BankAccount();
        RenameAccount.renameAccount(account, "Savings");
        assertEquals("Savings", account.getAccountName());
    }

    @Test
    public void testInvalidAccountName() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> {
            RenameAccount.renameAccount(account, "");
        });

        assertEquals("Bank Account", account.getAccountName());
    }

    @Test
    public void testBalanceUnchangedAfterRename() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        RenameAccount.renameAccount(account, "Checking");
        assertEquals(100, account.getBalance(), 0.01);
    }

    @Test
    public void testRenameMultipleAccounts() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        RenameAccount.renameAccount(firstAccount, "Checking");
        RenameAccount.renameAccount(secondAccount, "Savings");

        assertEquals("Checking", firstAccount.getAccountName());
        assertEquals("Savings", secondAccount.getAccountName());
    }
}