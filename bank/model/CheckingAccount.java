package com.bank.model;

/**
 * INHERITANCE + POLYMORPHISM
 *
 * Inheritance: CheckingAccount IS-A Account.
 *
 * Polymorphism (overriding): a CheckingAccount allows an overdraft (you can go
 * negative up to a limit) and earns no interest. Same method names as
 * SavingsAccount, completely different behavior — that is polymorphism.
 */
public class CheckingAccount extends Account {

    private final double overdraftLimit; // how far below zero it may go

    public CheckingAccount(String accountNumber, String ownerName,
                           double openingBalance, double overdraftLimit) {
        super(accountNumber, ownerName, openingBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (getBalance() - amount < -overdraftLimit) {
            System.out.printf("  [x] Withdrawal of %.2f denied on %s: exceeds overdraft limit %.2f%n",
                    amount, getAccountNumber(), overdraftLimit);
            return false;
        }
        adjustBalance(-amount);
        System.out.printf("  [-] Withdrew %.2f from %s. New balance: %.2f%n",
                amount, getAccountNumber(), getBalance());
        return true;
    }

    @Override
    public void applyInterest() {
        // Checking accounts earn no interest — polymorphism means each type
        // can respond to the same call in its own way (even by doing nothing).
        System.out.printf("  [%%] %s is a checking account; no interest applied.%n",
                getAccountNumber());
    }

    @Override
    public String accountType() {
        return "CHECKING";
    }
}
