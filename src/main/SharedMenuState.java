package main;

import java.util.Scanner;

public class SharedMenuState {

    private final Scanner keyboardInput;
    private final Bank bank;
    private UserAccount loggedInUser;
    private BankAccount selectedBankAccount;

    public SharedMenuState(Scanner keyboardInput, Bank bank) {
        this.keyboardInput = keyboardInput;
        this.bank = bank;
        this.loggedInUser = null;
        this.selectedBankAccount = null;
    }

    public Scanner getKeyboardInput() {
        return keyboardInput;
    }

    public Bank getBank() {
        return bank;
    }

    public BankAccount getSelectedBankAccount() {
        return selectedBankAccount;
    }

    public UserAccount getLoggedInUser() {
        return loggedInUser;
    }

    public void setLoggedInUser(UserAccount loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public void setSelectedBankAccount(BankAccount selectedBankAccount) {
        this.selectedBankAccount = selectedBankAccount;
    }
}
