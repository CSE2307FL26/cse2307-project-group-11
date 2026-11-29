package test;

import main.Bank;
import main.UserAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    @Test
    public void testBankStartsWithOneAccount() {
        Bank bank = new Bank();
        int numberOfAccounts = bank.getAccountCount();
        assertEquals(1, numberOfAccounts);
    }

    @Test
    public void testFirstAccountIsAnAdmin() {
        Bank bank = new Bank();
        UserAccount account = bank.getAccount(0);
        assertTrue(account.isAdmin());
    }

    @Test
    public void testOnlyOneUserAddedAtATime() {
        Bank bank = new Bank();
        bank.createUserAccount("Account");
        int numberOfAccounts = bank.getAccountCount();
        assertEquals(2, numberOfAccounts);
    }

    @Test
    public void testCreateUserAccountAddsNonAdminUser() {
        Bank bank = new Bank();
        bank.createUserAccount("Account");
        UserAccount account = bank.getAccount(1);
        assertFalse(account.isAdmin());
    }

    @Test
    public void testDuplicateAccountNamesNotAllowed() {
        Bank bank = new Bank();
        bank.createUserAccount("Account 1");
        try {
            bank.createUserAccount("Account 1");
            fail();
        } catch (IllegalStateException _) {
        }
    }
    @Test
    public void testInitialAccount() {
        Bank bank = new Bank();
        assertEquals(1, bank.getAccountCount());
    }

    @Test
    public void testCreateAdditionalAccount() {
        Bank bank = new Bank();
        bank.createUserAccount("Account");

        assertEquals(2, bank.getAccountCount());
    }
}