package com.bank.model;

/**
 * ABSTRACTION + ENCAPSULATION
 *
 * Abstraction: This abstract class defines *what* every account can do
 * (deposit, withdraw, apply interest) without dictating the exact rules for
 * every account type. Callers deal with the concept of an "Account" and never
 * need to know the concrete type.
 *
 * Encapsulation: The balance is a private field. It can only be changed through
 * controlled methods (deposit/withdraw) that enforce validation rules. No outside
 * code can set a negative balance or mutate it directly.
 */
public abstract class Account {

    // ----- ENCAPSULATION: private state, exposed only via controlled methods -----
    private final String accountNumber;
    private final String ownerName;
    private double balance;

    protected Account(String accountNumber, String ownerName, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = openingBalance;
    }

    public final String getAccountNumber() {
        return accountNumber;
    }

    public final String getOwnerName() {
        return ownerName;
    }

    public final double getBalance() {
        return balance;
    }

    /**
     * Deposit money. Encapsulation guarantees the amount is validated
     * before the private balance is ever touched.
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.printf("  [+] Deposited %.2f into %s. New balance: %.2f%n",
                amount, accountNumber, balance);
    }

    /**
     * Protected helper so subclasses can adjust the balance safely
     * (e.g. after their own withdrawal rules pass) without exposing
     * the field itself to the outside world.
     */
    protected final void adjustBalance(double delta) {
        balance += delta;
    }

    /**
     * ABSTRACTION: every account withdraws, but *how* the rules work
     * differs per type. Subclasses must provide the implementation.
     * This is also the hook that enables POLYMORPHISM.
     */
    public abstract boolean withdraw(double amount);

    /**
     * ABSTRACTION: interest logic varies by account type; the concept
     * "apply interest" is common, the implementation is not.
     */
    public abstract void applyInterest();

    /** ABSTRACTION: a label describing the account type. */
    public abstract String accountType();

    @Override
    public String toString() {
        return String.format("%s | %s | Owner: %s | Balance: %.2f",
                accountType(), accountNumber, ownerName, getBalance());
    }
}
