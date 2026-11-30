package main;

import java.util.Scanner;

public class SharedMenuState {

    private final Scanner keyboardInput;
    private final Bank bank;
    private final UserAccount userAccount;
    private final BankAccount selectedBankAccount;

    public SharedMenuState(Scanner keyboardInput, Bank bank, UserAccount userAccount, BankAccount selectedBankAccount) {
        this.keyboardInput = keyboardInput;
        this.bank = bank;
        this.userAccount = userAccount;
        this.selectedBankAccount = selectedBankAccount;
    }

    public Scanner getKeyboardInput() {
        return keyboardInput;
    }

    public Bank getBank() {
        return bank;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    public BankAccount getSelectedBankAccount() {
        return selectedBankAccount;
    }

}
