package com.example.bank;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new LinkedHashMap<>();

    public void addAccount(Account account) {
        if (accounts.putIfAbsent(account.getAccountNumber(), account) != null)
            throw new IllegalArgumentException("Account number already exists.");
    }

    public Account findAccount(String number) {
        Account account = accounts.get(number);
        if (account == null) throw new IllegalArgumentException("Account not found: " + number);
        return account;
    }

    public Collection<Account> getAccounts() { return java.util.List.copyOf(accounts.values()); }

    public void transfer(String from, String to, BigDecimal amount) throws InsufficientFundsException {
        Account.transfer(findAccount(from), findAccount(to), amount);
    }
}
