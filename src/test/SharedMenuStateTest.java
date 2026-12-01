package test;

import main.Bank;
import main.BankAccount;
import main.SharedMenuState;
import main.UserAccount;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertSame;

public class SharedMenuStateTest {

    @Test
    public void testSelectedBankAccountCanBeChanged() {
        Bank bank = new Bank();
        UserAccount user = new UserAccount("Test User");
        BankAccount firstAccount = user.getAccount(0);
        BankAccount secondAccount = user.createBankAccount();
        SharedMenuState state = new SharedMenuState(
                new Scanner(""),
                bank,
                user,
                firstAccount);

        state.setSelectedBankAccount(secondAccount);

        assertSame(secondAccount, state.getSelectedBankAccount());
    }
}
