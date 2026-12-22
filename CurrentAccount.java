package com.example.bank;

import java.math.BigDecimal;

public class CurrentAccount extends Account {
    private final BigDecimal overdraftLimit;

    public CurrentAccount(String number, String name, BigDecimal openingBalance, BigDecimal overdraftLimit) {
        super(number, name, openingBalance);
        if (overdraftLimit == null || overdraftLimit.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        this.overdraftLimit = overdraftLimit;
    }

    public BigDecimal getOverdraftLimit() { return overdraftLimit; }

    @Override
    protected boolean canWithdraw(BigDecimal amount) {
        return getBalance().subtract(amount).compareTo(overdraftLimit.negate()) >= 0;
    }
}
