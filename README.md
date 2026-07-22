# Banking System — Four OOP Concepts in Java

A single-domain Java application (a simple bank) that demonstrates all four
pillars of Object-Oriented Programming.

## The 4 OOP concepts, and where each lives

| Concept | Where | What it shows |
|---|---|---|
| **Abstraction** | `Account` (abstract class) | Defines *what* an account does (`withdraw`, `applyInterest`, `accountType`) without fixing *how*. Callers use the `Account` type, never the concretes. |
| **Encapsulation** | `Account.balance` (private) | Balance is `private`; it changes only through validated `deposit()` / `withdraw()`. No code can set an illegal balance. `Bank.accounts` is likewise private. |
| **Inheritance** | `SavingsAccount`, `CheckingAccount` | Both `extends Account`, reusing its state and shared behavior (IS-A relationship). |
| **Polymorphism** | `Bank.applyMonthlyInterest()` | One loop over `List<Account>` calls `applyInterest()` / `withdraw()`; the JVM dispatches to the correct subclass at runtime. Same call, different behavior. |

## Project layout

```
src/com/bank/model/
    Account.java           # abstract base — Abstraction + Encapsulation
    SavingsAccount.java     # subclass — Inheritance + Polymorphism (min balance, interest)
    CheckingAccount.java    # subclass — Inheritance + Polymorphism (overdraft, no interest)
    Bank.java               # holds List<Account> — Encapsulation + Polymorphism
src/com/bank/app/
    BankingDemo.java        # main() — exercises all four pillars
```

## Build & run

```bash
javac -d out $(find src -name "*.java")
java -cp out com.bank.app.BankingDemo
```

## What the demo does

- Opens a savings and a checking account (inheritance/abstraction).
- Runs deposits and withdrawals through validated methods (encapsulation).
- Shows the two account types reacting differently to the *same* `withdraw` and
  `applyInterest` calls (polymorphism): savings enforces a minimum balance and
  earns interest; checking allows an overdraft and earns none.
