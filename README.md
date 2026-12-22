# Bank Account System (Java OOP)

A console-based banking application demonstrating **encapsulation, inheritance, abstraction, polymorphism, custom exceptions, transaction history, and JUnit 5 testing**.

## Features
- Abstract `Account` class with private balance and account details.
- `SavingsAccount` enforces a minimum balance and supports interest.
- `CurrentAccount` supports an overdraft limit.
- Custom `InsufficientFundsException`.
- Transaction history records date/time, transaction type, amount, and resulting balance.
- Menu options: open account, deposit, withdraw, transfer, print statement, exit.
- Transfers validate before changing either account; a rejected transfer leaves both balances unchanged.
- Zero and negative transaction amounts are rejected.

## Requirements
- Java 17+
- Maven 3.8+

## Run the application
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.bank.Main"
```

If the Maven exec plugin is not configured on your system, run `com.example.bank.Main` from your IDE, or compile and run with:
```bash
mvn package
java -cp target/classes com.example.bank.Main
```

## Run tests
```bash
mvn test
```

The JUnit suite covers deposits, invalid amounts, savings withdrawals, current-account overdraft, successful transfers, failed-transfer atomicity, and transaction history.

## Project structure
```text
src/
  main/java/com/example/bank/
    Account.java
    Bank.java
    CurrentAccount.java
    InsufficientFundsException.java
    Main.java
    SavingsAccount.java
    Transaction.java
  test/java/com/example/bank/
    BankAccountTest.java
pom.xml
README.md
```

## Push to a public GitHub repository
1. Sign in to GitHub and create a **Public** repository named `BankAccountSystem`.
2. Extract this ZIP, open a terminal in the extracted folder, and run:
```bash
git init
git add .
git commit -m "Add Java bank account system with JUnit tests"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/BankAccountSystem.git
git push -u origin main
```
3. Replace `YOUR-USERNAME` with your GitHub username.
4. Open the repository page and confirm the source files, tests, and README are visible.

## Design notes
- Monetary values use `BigDecimal` rather than `double`.
- `Account.balance` is private; updates happen only through account operations.
- `Account.transfer` uses a shared lock and checks withdrawal eligibility before applying either side of the transfer.
- Savings interest rate is a decimal fraction (for example, `0.04` means 4%).
