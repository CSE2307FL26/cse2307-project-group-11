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
    public void testBankStartsWithAdminAccount() {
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
    public void testDuplicateAccountNamesNotAllowed() {
        Bank bank = new Bank();
        bank.createUserAccount("Account 1");

        assertThrows(IllegalArgumentException.class,
                () -> bank.createUserAccount("Account 1"));

        assertEquals(2, bank.getAccountCount());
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