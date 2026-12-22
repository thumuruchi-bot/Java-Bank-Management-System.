package com.example.bank;

import java.math.BigDecimal;

public class SavingsAccount extends Account {
    private final BigDecimal minimumBalance;
    private final BigDecimal interestRate;

    public SavingsAccount(String number, String name, BigDecimal openingBalance,
                          BigDecimal minimumBalance, BigDecimal interestRate) {
        super(number, name, openingBalance);
        if (minimumBalance == null || minimumBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Minimum balance cannot be negative.");
        if (interestRate == null || interestRate.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        if (openingBalance.compareTo(minimumBalance) < 0)
            throw new IllegalArgumentException("Opening balance must meet the minimum balance.");
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    public BigDecimal getMinimumBalance() { return minimumBalance; }
    public BigDecimal getInterestRate() { return interestRate; }

    @Override
    protected boolean canWithdraw(BigDecimal amount) {
        return getBalance().subtract(amount).compareTo(minimumBalance) >= 0;
    }

    public void addInterest() {
        BigDecimal interest = getBalance().multiply(interestRate);
        if (interest.compareTo(BigDecimal.ZERO) > 0) deposit(interest);
    }
}
