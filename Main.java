package com.example.bank;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final Bank BANK = new Bank();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- BANK ACCOUNT SYSTEM ---");
            System.out.println("1. Open account  2. Deposit  3. Withdraw  4. Transfer  5. Statement  6. Exit");
            System.out.print("Choose: ");
            String choice = SC.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> openAccount();
                    case "2" -> deposit();
                    case "3" -> withdraw();
                    case "4" -> transfer();
                    case "5" -> statement();
                    case "6" -> { System.out.println("Thank you!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void openAccount() {
        System.out.print("Account number: "); String no = SC.nextLine();
        System.out.print("Holder name: "); String name = SC.nextLine();
        System.out.print("Opening balance: "); BigDecimal balance = new BigDecimal(SC.nextLine());
        System.out.print("Type (S=savings, C=current): "); String type = SC.nextLine().trim().toUpperCase();
        Account account;
        if (type.equals("S")) {
            System.out.print("Minimum balance: "); BigDecimal min = new BigDecimal(SC.nextLine());
            System.out.print("Interest rate (e.g. 0.04 for 4%): "); BigDecimal rate = new BigDecimal(SC.nextLine());
            account = new SavingsAccount(no, name, balance, min, rate);
        } else if (type.equals("C")) {
            System.out.print("Overdraft limit: "); BigDecimal limit = new BigDecimal(SC.nextLine());
            account = new CurrentAccount(no, name, balance, limit);
        } else { throw new IllegalArgumentException("Choose S or C."); }
        BANK.addAccount(account);
        System.out.println("Account opened: " + account);
    }

    private static void deposit() {
        Account a = BANK.findAccount(read("Account number: "));
        a.deposit(new BigDecimal(read("Amount: ")));
        System.out.println("Deposit successful. Balance: " + a.getBalance());
    }

    private static void withdraw() throws InsufficientFundsException {
        Account a = BANK.findAccount(read("Account number: "));
        a.withdraw(new BigDecimal(read("Amount: ")));
        System.out.println("Withdrawal successful. Balance: " + a.getBalance());
    }

    private static void transfer() throws InsufficientFundsException {
        String from = read("From account: "), to = read("To account: ");
        BANK.transfer(from, to, new BigDecimal(read("Amount: ")));
        System.out.println("Transfer successful.");
    }

    private static void statement() {
        Account a = BANK.findAccount(read("Account number: "));
        System.out.println("\nDate | Type | Amount | Balance after");
        for (Transaction t : a.getTransactionHistory())
            System.out.printf("%s | %s | %s | %s%n", t.date(), t.type(), t.amount(), t.balanceAfter());
        System.out.println("Current balance: " + a.getBalance());
    }

    private static String read(String prompt) { System.out.print(prompt); return SC.nextLine().trim(); }
}
