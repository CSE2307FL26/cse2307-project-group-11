package test;

import main.Bank;
import main.BankAccount;
import main.SharedMenuState;
import main.UserAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;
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

    @Test
    public void testNewAccountTotalBalance() {
        UserAccount user = new UserAccount("Account", false);

        assertEquals(0, user.calculateTotalBalance(), 0.01);
    }

    @Test
    public void testSingleAccountTotalBalance() {
        UserAccount user = new UserAccount("Account", false);
        user.getAccount(0).deposit(100);

        assertEquals(100, user.calculateTotalBalance(), 0.01);
    }

    @Test
    public void testMultipleAccountsTotalBalance() {
        UserAccount user = new UserAccount("Account", false);
        user.getAccount(0).deposit(100);
        user.createBankAccount().deposit(200);

        assertEquals(300, user.calculateTotalBalance(), 0.01);
    }

    @Test
    public void testTotalBalanceAfterWithdrawal() {
        UserAccount user = new UserAccount("Account", false);
        user.getAccount(0).deposit(100);
        user.createBankAccount().deposit(200);
        user.getAccount(0).withdraw(50);

        assertEquals(250, user.calculateTotalBalance(), 0.01);
    }

    @Test
    public void testUserCanDeleteEmptyAccount() {
        UserAccount user = new UserAccount("Account", false);
        user.createBankAccount();
        int originalNumberOfAccounts = user.getNumberOfBankAccounts();
        user.deleteAccount(1);
        int newNumberOfAccounts = user.getNumberOfBankAccounts();
        assertEquals(1, originalNumberOfAccounts - newNumberOfAccounts);
    }

    @Test
    public void testUserCannotHaveLessThanOneBankAccount() {
        UserAccount user = new UserAccount("Account", false);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(0));
    }

    @Test
    public void testOnlyEmptyAccountsCanBeDeleted() {
        UserAccount user = new UserAccount("Account", false);
        user.createBankAccount().deposit(100);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(1));
    }

    @Test
    public void testNegativeBalanceAccountsCannotBeDeleted() {
        UserAccount user = new UserAccount("Account", false);
        user.createBankAccount().chargeFee(10);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(1));
    }

    @Test
    public void testSwitchBankAccount() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount account1 = user.getAccount(0);
        BankAccount account2 = user.createBankAccount();
        SharedMenuState state = new SharedMenuState(new Scanner(""), new Bank());
        state.setLoggedInUser(user);
        state.setSelectedBankAccount(account1);
        state.setSelectedBankAccount(account2);
        assertSame(account2, state.getSelectedBankAccount());
    }

    @Test
    public void testSwitchBackToOriginalAccount() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount account1 = user.getAccount(0);
        BankAccount account2 = user.createBankAccount();
        SharedMenuState state = new SharedMenuState(new Scanner(""), new Bank());
        state.setLoggedInUser(user);
        state.setSelectedBankAccount(account1);
        state.setSelectedBankAccount(account2);
        state.setSelectedBankAccount(account1);
        assertSame(account1, state.getSelectedBankAccount());
    }

    @Test
    public void testDepositAfterSwitchingAccount() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount account1 = user.getAccount(0);
        BankAccount account2 = user.createBankAccount();
        account1.deposit(100);
        SharedMenuState state = new SharedMenuState(new Scanner(""), new Bank());
        state.setLoggedInUser(user);
        state.setSelectedBankAccount(account1);
        state.setSelectedBankAccount(account2);
        state.getSelectedBankAccount().deposit(200);
        assertEquals(100, account1.getBalance(), 0.01);
        assertEquals(200, account2.getBalance(), 0.01);
    }
}