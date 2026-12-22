package com.example.bank;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private BigDecimal balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, BigDecimal openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) throw new IllegalArgumentException("Account number is required.");
        if (holderName == null || holderName.isBlank()) throw new IllegalArgumentException("Holder name is required.");
        validatePositive(openingBalance);
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        addTransaction("OPEN", openingBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public synchronized BigDecimal getBalance() { return balance; }

    public synchronized void deposit(BigDecimal amount) {
        validatePositive(amount);
        balance = balance.add(amount);
        addTransaction("DEPOSIT", amount);
    }

    public synchronized void withdraw(BigDecimal amount) throws InsufficientFundsException {
        validatePositive(amount);
        if (!canWithdraw(amount)) {
            throw new InsufficientFundsException("Withdrawal not allowed for account " + accountNumber);
        }
        applyWithdrawal(amount);
    }

    protected abstract boolean canWithdraw(BigDecimal amount);

    private void applyWithdrawal(BigDecimal amount) {
        balance = balance.subtract(amount);
        addTransaction("WITHDRAW", amount);
    }

    public synchronized List<Transaction> getTransactionHistory() {
        return List.copyOf(history);
    }

    private void addTransaction(String type, BigDecimal amount) {
        history.add(new Transaction(LocalDateTime.now(), type, amount, balance));
    }

    protected static void validatePositive(BigDecimal amount) {
        Objects.requireNonNull(amount, "Amount is required.");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    // The global transfer lock makes validation and both balance updates one atomic operation.
    private static final Object TRANSFER_LOCK = new Object();

    public static void transfer(Account from, Account to, BigDecimal amount)
            throws InsufficientFundsException {
        Objects.requireNonNull(from, "Source account is required.");
        Objects.requireNonNull(to, "Destination account is required.");
        validatePositive(amount);
        if (from == to) throw new IllegalArgumentException("Cannot transfer to the same account.");

        synchronized (TRANSFER_LOCK) {
            synchronized (from) {
                synchronized (to) {
                    if (!from.canWithdraw(amount)) {
                        throw new InsufficientFundsException("Transfer declined: insufficient available funds.");
                    }
                    from.applyWithdrawal(amount);
                    to.balance = to.balance.add(amount);
                    to.addTransaction("TRANSFER_IN", amount);
                }
            }
        }
    }

    @Override
    public String toString() {
        return accountNumber + " | " + holderName + " | Balance: " + getBalance();
    }
}
