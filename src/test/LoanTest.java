package test;

import main.BankAccount;
import main.Loan;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoanTest {

    @Test
    public void testLoanAddsBorrowedFundsAndDebt() {
        BankAccount account = new BankAccount();

        Loan loan = new Loan(100, 0, account);

        assertEquals(100, account.getBalance(), 0.01);
        assertEquals(100, loan.getOwed(), 0.01);
        assertEquals(1, account.getDebts().size());
    }

    @Test
    public void testPartialPaymentReducesLoanAndBalance() {
        BankAccount account = new BankAccount();
        Loan loan = new Loan(100, 0, account);

        boolean paidOff = loan.payOff(account, 40);

        assertFalse(paidOff);
        assertEquals(60, loan.getOwed(), 0.01);
        assertEquals(60, account.getBalance(), 0.01);
        assertTrue(account.getDebts().contains(loan));
    }

    @Test
    public void testInterestAccruesAfterOneMonthInterval() {
        BankAccount account = new BankAccount();
        long[] now = {1000}; // so the lambda can scope the value

        Loan loan = new Loan(100, 10, account, () -> now[0]);
        now[0] += 30000;

        assertEquals(110, loan.getOwed(), 0.01);
    }

    @Test
    public void testOverpaymentIsCappedAndLoanIsRemoved() {
        BankAccount account = new BankAccount();
        Loan loan = new Loan(100, 0, account);

        boolean paidOff = loan.payOff(account, 150);

        assertTrue(paidOff);
        assertEquals(0, loan.getOwed(), 0.01);
        assertEquals(0, account.getBalance(), 0.01);
        assertFalse(account.getDebts().contains(loan));
    }
}
