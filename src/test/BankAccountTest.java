package test;

import main.Bank;
import main.BankAccount;
import main.Transaction;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import main.TransactionType;
import main.UserAccount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

        Transaction firstTransaction = new Transaction(TransactionType.DEPOSIT,50,testAccount,testAccount);
        assertEquals(firstTransaction,transactions.get(0));
    }
    @Test
    public void testTransactionHistoryOfMultipleDeposits() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        testAccount.deposit(20);
        ArrayList<Transaction> transactions = testAccount.getTransactionHistory();

        Transaction firstTransaction = new Transaction(TransactionType.DEPOSIT,50, testAccount, testAccount);
        Transaction secondTransaction = new Transaction(TransactionType.DEPOSIT,20, testAccount, testAccount);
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

        Transaction withdrawal = new Transaction(TransactionType.WITHDRAW,50,testAccount,testAccount);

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
                testAccount.getTransactionsByType(TransactionType.WITHDRAW);

        assertEquals(2, transactions.size());
        assertEquals(new Transaction(TransactionType.WITHDRAW,30,testAccount,testAccount), transactions.get(0));
        assertEquals(new Transaction(TransactionType.WITHDRAW,20,testAccount,testAccount), transactions.get(1));
    }

    @Test
    public void testFilterNoMatchingTransactions() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType(TransactionType.WITHDRAW);

        assertEquals(0, transactions.size());
    }

    @Test
    public void testFilterEmptyTransactionHistory() {
        BankAccount testAccount = new BankAccount();

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType(TransactionType.DEPOSIT);

        assertEquals(0, transactions.size());
    }

    @Test
    public void testFilterDeposits() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.withdraw(30);
        testAccount.deposit(50);

        ArrayList<Transaction> transactions =
                testAccount.getTransactionsByType(TransactionType.DEPOSIT);

        assertEquals(2, transactions.size());
        assertEquals(new Transaction(TransactionType.DEPOSIT,100,testAccount,testAccount), transactions.get(0));
        assertEquals(new Transaction(TransactionType.DEPOSIT,50,testAccount,testAccount), transactions.get(1));
    }

    @Test
    public void testFilterTransfers() {
        BankAccount fromAccount = new BankAccount();
        BankAccount toAccount = new BankAccount();

        fromAccount.deposit(100);
        fromAccount.transferMoney(toAccount, 30);

        ArrayList<Transaction> transactions =
                fromAccount.getTransactionsByType(TransactionType.MONEY_TRANSFER);

        assertEquals(1, transactions.size());
        assertEquals(new Transaction(TransactionType.MONEY_TRANSFER, 30, fromAccount, toAccount),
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
                account1.getTransactionsByType(TransactionType.DEPOSIT).size());

        assertEquals(new Transaction(TransactionType.DEPOSIT, 100, account1, account1),
                account1.getTransactionsByType(TransactionType.DEPOSIT).get(0));

        assertEquals(new Transaction(TransactionType.DEPOSIT, 200, account2, account2),
                account2.getTransactionsByType(TransactionType.DEPOSIT).get(0));

        assertEquals(0, account2.getTransactionsByType(TransactionType.WITHDRAW).size());
    }
    public void testDefaultAccountName() {
        BankAccount account = new BankAccount();
        assertEquals("Bank Account", account.getAccountName());
    }

    @Test
    public void testRenameAccount() {
        BankAccount account = new BankAccount();
        account.renameAccount("Savings");
        assertEquals("Savings", account.getAccountName());
    }

    @Test
    public void testInvalidAccountName() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> account.renameAccount(""));

        assertEquals("Bank Account", account.getAccountName());
    }

    @Test
    public void testBalanceUnchangedAfterRename() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        account.renameAccount("Checking");
        assertEquals(100, account.getBalance(), 0.01);
    }

    @Test
    public void testRenameMultipleAccounts() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.renameAccount("Checking");
        secondAccount.renameAccount("Savings");

        assertEquals("Checking", firstAccount.getAccountName());
        assertEquals("Savings", secondAccount.getAccountName());
    }
    @Test
    public void testSuccessfulTransfer() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(500);
        firstAccount.transferMoney(secondAccount, 100);

        assertEquals(400, firstAccount.getBalance(), 0.01);
        assertEquals(100, secondAccount.getBalance(), 0.01);
    }

    @Test
    public void testInsufficientBalanceWhenTransferringBetweenBankAccounts() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> firstAccount.transferMoney(secondAccount, 200));

        assertEquals(100, firstAccount.getBalance(), 0.01);
        assertEquals(0, secondAccount.getBalance(), 0.01);
    }

    @Test
    public void testNegativeTransferAmount() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> firstAccount.transferMoney(secondAccount, -50));
    }

    @Test
    public void testZeroTransferAmount() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        assertThrows(IllegalArgumentException.class, () -> firstAccount.transferMoney(secondAccount, 0));
    }

    @Test
    public void testTransferToSameAccount() {
        BankAccount account = new BankAccount();
        account.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> account.transferMoney(account, 50));

        assertEquals(100, account.getBalance(), 0.01);
    }

    @Test
    public void testTotalBalanceUnchangedAfterTransfer() {
        UserAccount user = new UserAccount("Account",false);

        BankAccount firstAccount = user.getAccount(0);
        BankAccount secondAccount = user.createBankAccount();

        firstAccount.deposit(500);
        secondAccount.deposit(200);

        firstAccount.transferMoney(secondAccount, 100);

        assertEquals(700, user.calculateTotalBalance(), 0.01);
    }

    @Test
    public void testTransactionHistoryWithDifferentTransactionTypes() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(50);
        testAccount.withdraw(20);
        testAccount.chargeFee(10);
        ArrayList<Transaction> transactions = testAccount.getTransactionHistory();

        Transaction firstTransaction = new Transaction(TransactionType.DEPOSIT,50,testAccount,testAccount);
        Transaction secondTransaction = new Transaction(TransactionType.WITHDRAW,20,testAccount,testAccount);
        Transaction thirdTransaction = new Transaction(TransactionType.ADMIN_FEE, 10,testAccount,testAccount);
        assertEquals(firstTransaction,transactions.get(0));
        assertEquals(secondTransaction,transactions.get(1));
        assertEquals(thirdTransaction,transactions.get(2));
    }

    @Test
    public void testFrozenAccountCannotMakeDeposits() {
        BankAccount testAccount = new BankAccount();
        testAccount.freezeAccount();
        assertThrows(IllegalStateException.class,() -> testAccount.deposit(100));
    }

    @Test
    public void testFrozenAccountCannotMakeWithdraws() {
        BankAccount testAccount = new BankAccount();
        testAccount.deposit(100);
        testAccount.freezeAccount();
        assertThrows(IllegalStateException.class,() -> testAccount.withdraw(10));
    }
    @Test
    public void testFrozenAccountCanBeUnfrozen() {
        BankAccount testAccount = new BankAccount();
        testAccount.freezeAccount();
        testAccount.unfreezeAccount();
        assertDoesNotThrow(() -> testAccount.deposit(10));
    }

    @Test
    public void testFrozenAccountCannotTakeOutLoans() {
        BankAccount testAccount = new BankAccount();
        testAccount.freezeAccount();
        assertThrows(IllegalStateException.class, () -> testAccount.loanBorrow(100,10));
    }
}

