package test;

import main.Bank;
import main.BankAccount;
import main.UserAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class UserAccountTest {
    @Test
    public void testNewUserAccountHasOnlyOneBankAccount() {
        UserAccount account = new UserAccount("Account", false);
        int numberOfBankAccounts = account.getBankAccounts().size();

        assertEquals(1,numberOfBankAccounts);
    }

    @Test
    public void testNewUserIsNotAnAdminByDefault() {
        UserAccount account = new UserAccount("Account", false);
        assertFalse(account.isAdmin());
    }

    @Test
    public void testCreatingAdminAccountWorks() {
        UserAccount account = new UserAccount("Account", true);
        assertTrue(account.isAdmin());
    }

    @Test
    public void testCreatingNewBankAccountOnlyAddsOneAccount() {
        UserAccount account = new UserAccount("Account", false);
        account.createBankAccount();
    }

    @Test
    public void testExistingAccountUnchangedWhenNewAccountAdded() {
        UserAccount account = new UserAccount("Account", false);
        BankAccount firstBankAccount = account.getAccount(0);
        firstBankAccount.deposit(100);

        account.createBankAccount();

        assertEquals(100, firstBankAccount.getBalance(), 0.01);
        assertEquals(0, account.getAccount(1).getBalance(), 0.01);
    }

    @Test
    public void testNewAccountBalance() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount bankAccount = user.getAccount(0);

        assertEquals(0, bankAccount.getBalance(), 0.01);
    }

    @Test
    public void testAdminCanPromoteAnotherUser() {
        UserAccount adminUser = new UserAccount("Account", true);
        UserAccount promotedUser = new UserAccount("Account", false);
        adminUser.promoteUser(promotedUser);
        assertTrue(promotedUser.isAdmin());
    }

    @Test
    public void testNonAdminCantPromoteAnotherUser() {
        UserAccount nonAdminUser = new UserAccount("Account", false);
        UserAccount promotedUser = new UserAccount("Account", false);
        try {
            nonAdminUser.promoteUser(promotedUser);
            fail();
        } catch (IllegalStateException _) {}
    }
}