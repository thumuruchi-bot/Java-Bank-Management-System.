# Java Bank Management System

## Project Overview
A simple Java-based Bank Management System that allows users to manage bank accounts and perform basic banking operations through a console menu.

## Features
- Open Savings and Current Accounts
- Deposit money
- Withdraw money
- Transfer money between accounts
- View account transaction history
- Encapsulation and inheritance
- Custom exception handling
- JUnit 5 unit testing

## Technologies Used
- Java 21
- Apache Maven
- JUnit 5
- Visual Studio Code

## Project Structure
```text
BankManagementSystem/
├── pom.xml
├── README.md
└── src/
    ├── src/
    │   ├── main/java/bank/
    │   │   ├── Account.java
    │   │   ├── SavingsAccount.java
    │   │   ├── CurrentAccount.java
    │   │   ├── Bank.java
    │   │   ├── Main.java
    │   │   └── InsufficientFundsException.java
    │   └── test/java/bank/
    │       └── BankTest.java
```

## How to Run
1. Open the project in VS Code.
2. Open the terminal in the project folder.
3. Run the tests:

```bash
mvn clean test
```

4. Run the application:

```bash
mvn package
java -cp target/classes bank.Main
```

## Testing
JUnit 5 tests cover deposits, withdrawals, insufficient funds, current account deposits, and successful transfers.

## Author
T. Ruchitha
