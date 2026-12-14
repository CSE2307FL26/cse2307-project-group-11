package test;

import main.Bank;
import main.BankAccount;
import main.Transaction;
import main.AccountTransfer;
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
    @Test
    public void testTransactionHistoryOfWithdrawal() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.withdraw(30);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionHistory();

        Transaction withdrawal = new Transaction("withdrawal", 30);

        assertEquals(2, transactions.size());
        assertEquals(withdrawal, transactions.get(1));
    }
    @Test
    public void testFilterWithdrawals() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.withdraw(30);
        testAccount.withdraw(20);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType("withdrawal");

        assertEquals(2, transactions.size());
        assertEquals(new Transaction("withdrawal", 30), transactions.get(0));
        assertEquals(new Transaction("withdrawal", 20), transactions.get(1));
    }

    @Test
    public void testFilterNoMatchingTransactions() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType("withdrawal");

        assertEquals(0, transactions.size());
    }

    @Test
    public void testFilterEmptyTransactionHistory() {
        BankAccount testAccount = new BankAccount();

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType("deposit");

        assertEquals(0, transactions.size());
    }

    @Test
    public void testFilterDeposits() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.withdraw(30);
        testAccount.deposit(50);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType("deposit");

        assertEquals(2, transactions.size());
        assertEquals(new Transaction("deposit", 100), transactions.get(0));
        assertEquals(new Transaction("deposit", 50), transactions.get(1));
    }

    @Test
    public void testFilterOutgoingTransfers() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();

        fromAccount.deposit(100);
        AccountTransfer.transferMoney(fromAccount, toAccount, 30);

        ArrayList<Transaction> transactions =
                fromAccount.getTransactionsByType("transfer_out");

        assertEquals(1, transactions.size());
        assertEquals(new Transaction("transfer_out", 30),
                transactions.get(0));
    }

    @Test
    public void testFilterIncomingTransfers() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();

        fromAccount.deposit(100);
        AccountTransfer.transferMoney(fromAccount, toAccount, 30);

        ArrayList<Transaction> transactions =
                toAccount.getTransactionsByType("transfer_in");

        assertEquals(1, transactions.size());
        assertEquals(new Transaction("transfer_in", 30),
                transactions.get(0));
    }

    @Test
    public void testFilterTransactionsOfDifferentAccounts() {
        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        account1.deposit(100);
        account2.deposit(200);
        account1.withdraw(30);

        assertEquals(1,
                account1.getTransactionsByType("deposit").size());

        assertEquals(new Transaction("deposit", 100),
                account1.getTransactionsByType("deposit").get(0));

        assertEquals(new Transaction("deposit", 200),
                account2.getTransactionsByType("deposit").get(0));

        assertEquals(0,
                account2.getTransactionsByType("withdrawal").size());
    }
}

