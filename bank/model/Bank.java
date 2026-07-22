package com.bank.model;

import java.util.ArrayList;
import java.util.List;

/**
 * ENCAPSULATION + POLYMORPHISM
 *
 * Encapsulation: the internal list of accounts is private; callers add and
 * retrieve accounts only through methods.
 *
 * Polymorphism: the Bank holds a List<Account> and treats every account the
 * same way. When it calls acc.applyInterest() or acc.withdraw(...), the JVM
 * dispatches to the correct SavingsAccount / CheckingAccount implementation at
 * runtime. The Bank code never checks the concrete type.
 */
public class Bank {

    private final String name;
    private final List<Account> accounts = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void openAccount(Account account) {
        accounts.add(account);
        System.out.printf("Opened account: %s%n", account);
    }

    /**
     * POLYMORPHISM in action: one loop, one method call, many behaviors.
     */
    public void applyMonthlyInterest() {
        System.out.println("\n--- Applying monthly interest to all accounts ---");
        for (Account acc : accounts) {
            acc.applyInterest(); // runtime dispatch decides savings vs checking
        }
    }

    public double totalAssets() {
        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }

    public void printStatement() {
        System.out.printf("%n===== %s — Account Statement =====%n", name);
        for (Account acc : accounts) {
            System.out.println("  " + acc);
        }
        System.out.printf("Total assets held by bank: %.2f%n", totalAssets());
        System.out.println("======================================");
    }
}
