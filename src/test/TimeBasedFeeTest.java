package test;

import main.BankAccount;
import main.TimeBasedFee;
import main.Transaction;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TimeBasedFeeTest {

    @Test
    public void testTimeBasedFeeIsAddedToAccount() {
        BankAccount account = new BankAccount();

        TimeBasedFee fee = new TimeBasedFee(5, 30000, "Monthly maintenance", account);

        assertTrue(account.getTimeBasedFees().contains(fee));
        assertEquals(1, account.getTimeBasedFees().size());
    }

    @Test
    public void testTimeBasedFeeChargesBalanceAndRecordsReason() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        long[] now = {1000};

        new TimeBasedFee(5, 30000, "Monthly maintenance", account, () -> now[0]);
        now[0] += 60000;

        assertEquals(90, account.getBalance(), 0.01);
        Transaction feeTransaction = account.getTransactionHistory().get(1);
        assertEquals("Monthly maintenance", feeTransaction.reason());
    }

    @Test
    public void testTimeBasedFeeCanBeRemoved() {
        BankAccount account = new BankAccount();
        TimeBasedFee fee = new TimeBasedFee(5, 30000, "Monthly maintenance", account);

        account.removeTimeBasedFee(fee);

        assertFalse(account.getTimeBasedFees().contains(fee));
        assertTrue(account.getTimeBasedFees().isEmpty());
    }
}
