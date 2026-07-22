package com.bank.model;

/**
 * INHERITANCE + POLYMORPHISM
 *
 * Inheritance: SavingsAccount IS-A Account. It reuses accountNumber, ownerName,
 * balance, deposit(), etc. from the parent class.
 *
 * Polymorphism (overriding): it provides its own version of withdraw(),
 * applyInterest() and accountType(). A SavingsAccount enforces a minimum
 * balance and earns interest.
 */
public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 100.0;
    private final double interestRate; // e.g. 0.04 for 4%

    public SavingsAccount(String accountNumber, String ownerName,
                          double openingBalance, double interestRate) {
        super(accountNumber, ownerName, openingBalance);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (getBalance() - amount < MIN_BALANCE) {
            System.out.printf("  [x] Withdrawal of %.2f denied on %s: must keep min balance %.2f%n",
                    amount, getAccountNumber(), MIN_BALANCE);
            return false;
        }
        adjustBalance(-amount);
        System.out.printf("  [-] Withdrew %.2f from %s. New balance: %.2f%n",
                amount, getAccountNumber(), getBalance());
        return true;
    }

    @Override
    public void applyInterest() {
        double interest = getBalance() * interestRate;
        adjustBalance(interest);
        System.out.printf("  [%%] Added %.2f interest (%.1f%%) to %s. New balance: %.2f%n",
                interest, interestRate * 100, getAccountNumber(), getBalance());
    }

    @Override
    public String accountType() {
        return "SAVINGS";
    }
}
