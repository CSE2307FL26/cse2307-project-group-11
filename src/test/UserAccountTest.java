package test;

import main.BankAccount;
import main.UserAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserAccountTest {
    @Test
    public void testNewUserAccountHasOnlyOneBankAccount() {
        UserAccount account = new UserAccount("Account", false);
        int numberOfBankAccounts = account.getBankAccounts().size();

        assertEquals(1, numberOfBankAccounts);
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
        } catch (IllegalStateException _) {
        }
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
        BankAccount bankAccount = user.createBankAccount();
        int originalNumberOfAccounts = user.getNumberOfBankAccounts();
        user.deleteAccount(bankAccount);
        int newNumberOfAccounts = user.getNumberOfBankAccounts();
        assertEquals(1, originalNumberOfAccounts - newNumberOfAccounts);
    }

    @Test
    public void testUserCannotHaveLessThanOneBankAccount() {
        UserAccount user = new UserAccount("Account", false);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(user.getAccount(0)));
    }

    @Test
    public void testOnlyEmptyAccountsCanBeDeleted() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount bankAccount = user.createBankAccount();
        bankAccount.deposit(100);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(bankAccount));
    }

    @Test
    public void testNegativeBalanceAccountsCannotBeDeleted() {
        UserAccount user = new UserAccount("Account", false);
        BankAccount bankAccount = user.createBankAccount();
        bankAccount.chargeFee(10);
        assertThrows(IllegalStateException.class, () -> user.deleteAccount(bankAccount));
    }

    @Test
    public void testSuccessfulPasswordChange() {
        UserAccount user = new UserAccount("Account", "1234", false);
        user.changePassword("1234", "5678");
        assertEquals("5678", user.getPassword());
    }

    @Test
    public void testIncorrectCurrentPassword() {
        UserAccount user = new UserAccount("Account", "1234", false);
        assertThrows(IllegalArgumentException.class,
                () -> user.changePassword("wrong", "5678"));
        assertEquals("1234", user.getPassword());
    }

    @Test
    public void testEmptyNewPassword() {
        UserAccount user = new UserAccount("Account", "1234", false);
        assertThrows(IllegalArgumentException.class,
                () -> user.changePassword("1234", ""));
        assertEquals("1234", user.getPassword());
    }

    @Test
    public void testSamePassword() {
        UserAccount user = new UserAccount("Account", "1234", false);
        assertThrows(IllegalArgumentException.class,
                () -> user.changePassword("1234", "1234"));
        assertEquals("1234", user.getPassword());
    }

    @Test
    public void testJointAccountIsSharedByBothUsers() {
        UserAccount user = new UserAccount("User", false);
        UserAccount other = new UserAccount("Other", false);

        BankAccount joint = user.createJointBankAccount(other);

        assertEquals(2, user.getNumberOfBankAccounts());
        assertEquals(2, other.getNumberOfBankAccounts());
        assertTrue(user.getBankAccounts().contains(joint));
        assertTrue(other.getBankAccounts().contains(joint));
    }

    @Test
    public void testJointAccountDepositVisibleToBothUsers() {
        UserAccount user = new UserAccount("User", false);
        UserAccount other = new UserAccount("Other", false);

        BankAccount joint = user.createJointBankAccount(other);
        joint.deposit(50);

        assertEquals(50, other.getAccount(1).getBalance());
    }

    @Test
    public void testJointAccountWithSelfOrNullThrows() {
        UserAccount user = new UserAccount("User", false);

        assertThrows(IllegalArgumentException.class, () -> user.createJointBankAccount(user));
        assertThrows(IllegalArgumentException.class, () -> user.createJointBankAccount(null));
        assertEquals(1, user.getNumberOfBankAccounts());
    }
}