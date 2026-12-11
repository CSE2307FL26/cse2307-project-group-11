package test;

import main.Bank;
import main.BankAccount;
import main.Transaction;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import main.UserAccount;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class BankAccountTest {

    @Test
    public void testDeposit() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        assertEquals(50, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testChargeFee() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        testAccount.chargeFee(10);
        assertEquals(40, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testInvalidDeposit() {
        BankAccount testAccount = new BankAccount();
        try {
            testAccount.deposit(-50);
            fail();
        } catch (IllegalArgumentException e) {
            // do nothing, test passes
        }
    }

    @Test
    public void testBalance() {
        BankAccount testAccount = new BankAccount();
        assertEquals(0, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testToStringShowsInitialBalance() {
        BankAccount testAccount = new BankAccount();
        assertEquals("Balance: 0.0", testAccount.toString());
    }

    @Test
    public void testToStringShowsUpdatedBalance() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(25);
        assertEquals("Balance: 25.0", testAccount.toString());
    }

    @Test
    public void testWithdraw() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.withdraw(50);
        assertEquals(50, testAccount.getBalance(), 0.01);
    }

    @Test
    public void testInvalidWithdraw() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        try{
            testAccount.withdraw(-50);
            fail();
        } catch (IllegalArgumentException e) {
            //do nothing, test passes.
        }
    }

    @Test
    public void testInsufficientBalance() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        try {
            testAccount.withdraw(200);
            fail();
        } catch (IllegalArgumentException e) {
            //do nothing
        }
    }

    @Test
    public void testNewAccountExists() {
        Bank bank = new Bank();
        UserAccount newAccount = bank.getAccount(0);

        assertNotNull(newAccount);
    }

    @Test
    public void testTransactionHistoryOfNewAccount() {
        BankAccount testAccount = new BankAccount();
        assertEquals(0, testAccount.getTransactionHistory().size());
    }

    @Test
    public void testTransactionHistoryOfSingleDeposit() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        ArrayList<Transaction> transactions = testAccount.getTransactionHistory();

        Transaction firstTransaction = new Transaction("deposit",50);
        assertEquals(firstTransaction,transactions.get(0));
    }
    @Test
    public void testTransactionHistoryOfMultipleDeposits() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        testAccount.deposit(20);
        ArrayList<Transaction> transactions = testAccount.getTransactionHistory();

        Transaction firstTransaction = new Transaction("deposit",50);
        Transaction secondTransaction = new Transaction("deposit",20);
        assertEquals(firstTransaction,transactions.get(0));
        assertEquals(secondTransaction,transactions.get(1));
    }
}
