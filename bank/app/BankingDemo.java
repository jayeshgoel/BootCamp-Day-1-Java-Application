package com.bank.app;

import com.bank.model.Account;
import com.bank.model.Bank;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;

/**
 * Entry point that exercises all four OOP pillars in a single banking use case:
 *
 *   1. ABSTRACTION   — code talks to the abstract Account type, not concretes.
 *   2. ENCAPSULATION — balance is private; only validated methods change it.
 *   3. INHERITANCE   — SavingsAccount / CheckingAccount extend Account.
 *   4. POLYMORPHISM  — same call, type-specific behavior at runtime.
 */
public class BankingDemo {

    public static void main(String[] args) {
        Bank bank = new Bank("Corretto Community Bank");

        // ---- INHERITANCE: two subclasses of the same base Account ----
        // ---- ABSTRACTION: we hold them as the abstract Account type ----
        Account alice = new SavingsAccount("SA-001", "Alice", 1000.0, 0.04);
        Account bob   = new CheckingAccount("CA-002", "Bob", 500.0, 300.0);

        bank.openAccount(alice);
        bank.openAccount(bob);

        System.out.println("\n--- Transactions ---");

        // ---- ENCAPSULATION: deposits/withdrawals go through validated methods ----
        alice.deposit(500.0);
        bob.deposit(200.0);

        // ---- POLYMORPHISM: identical calls, different rules per account type ----
        alice.withdraw(1600.0); // denied: would break savings min balance
        alice.withdraw(300.0);  // allowed
        bob.withdraw(900.0);    // allowed via overdraft (goes negative)
        bob.withdraw(200.0);    // denied: exceeds overdraft limit

        // ---- ENCAPSULATION: validation rejects illegal input ----
        try {
            alice.deposit(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] Rejected bad deposit: " + e.getMessage());
        }

        // ---- POLYMORPHISM: one loop applies the right interest logic to each ----
        bank.applyMonthlyInterest();

        bank.printStatement();
    }
}
