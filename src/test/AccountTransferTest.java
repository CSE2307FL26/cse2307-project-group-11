package test;

import main.BankAccount;
import main.AccountTransfer;
import main.UserAccount;
import main.TotalAccountBalance;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTransferTest {
    @Test
    public void testSuccessfulTransfer() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(500);
        AccountTransfer.transferMoney(firstAccount, secondAccount, 100);

        assertEquals(400, firstAccount.getBalance(), 0.01);
        assertEquals(100, secondAccount.getBalance(), 0.01);
    }

    @Test
    public void testInsufficientBalance() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> {
            AccountTransfer.transferMoney(firstAccount, secondAccount, 200);
        });

        assertEquals(100, firstAccount.getBalance(), 0.01);
        assertEquals(0, secondAccount.getBalance(), 0.01);
    }

    @Test
    public void testNegativeTransferAmount() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        firstAccount.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> {
            AccountTransfer.transferMoney(firstAccount, secondAccount, -50);
        });
    }

    @Test
    public void testZeroTransferAmount() {
        BankAccount firstAccount = new BankAccount();
        BankAccount secondAccount = new BankAccount();

        assertThrows(IllegalArgumentException.class, () -> {
            AccountTransfer.transferMoney(firstAccount, secondAccount, 0);
        });
    }

    @Test
    public void testTransferToSameAccount() {
        BankAccount account = new BankAccount();
        account.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> {
            AccountTransfer.transferMoney(account, account, 50);
        });

        assertEquals(100, account.getBalance(), 0.01);
    }

    @Test
    public void testTotalBalanceUnchangedAfterTransfer() {
        UserAccount user = new UserAccount("Account");

        BankAccount firstAccount = user.getAccount(0);
        BankAccount secondAccount = user.createBankAccount();

        firstAccount.deposit(500);
        secondAccount.deposit(200);

        AccountTransfer.transferMoney(firstAccount, secondAccount, 100);

        assertEquals(700, TotalAccountBalance.calculateTotalBalance(user), 0.01);
    }
}
