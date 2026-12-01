package test;

import main.UserAccount;
import main.TotalAccountBalance;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TotalAccountBalanceTest {
    @Test
    public void testNewAccountTotalBalance() {
        UserAccount user = new UserAccount("Account");

        assertEquals(0, TotalAccountBalance.calculateTotalBalance(user), 0.01);
    }

    @Test
    public void testSingleAccountTotalBalance() {
        UserAccount user = new UserAccount("Account");
        user.getAccount(0).deposit(100);

        assertEquals(100, TotalAccountBalance.calculateTotalBalance(user), 0.01);
    }

    @Test
    public void testMultipleAccountsTotalBalance() {
        UserAccount user = new UserAccount("Account");
        user.getAccount(0).deposit(100);
        user.createBankAccount().deposit(200);

        assertEquals(300, TotalAccountBalance.calculateTotalBalance(user), 0.01);
    }

    @Test
    public void testTotalBalanceAfterWithdrawal() {
        UserAccount user = new UserAccount("Account");
        user.getAccount(0).deposit(100);
        user.createBankAccount().deposit(200);
        user.getAccount(0).withdraw(50);

        assertEquals(250, TotalAccountBalance.calculateTotalBalance(user), 0.01);
    }
}