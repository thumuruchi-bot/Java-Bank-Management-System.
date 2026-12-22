package com.example.bank;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BigDecimal m(String value) { return new BigDecimal(value); }

    @Test void depositIncreasesBalance() {
        Account a = new SavingsAccount("S1", "Asha", m("1000"), m("100"), m("0.04"));
        a.deposit(m("250"));
        assertEquals(0, m("1250").compareTo(a.getBalance()));
    }

    @Test void zeroAndNegativeDepositsAreRejected() {
        Account a = new CurrentAccount("C1", "Ravi", m("500"), m("200"));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(m("0")));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(m("-1")));
        assertEquals(0, m("500").compareTo(a.getBalance()));
    }

    @Test void savingsWithdrawalRespectsMinimumBalance() {
        Account a = new SavingsAccount("S2", "Maya", m("1000"), m("200"), m("0.03"));
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(m("801")));
        assertEquals(0, m("1000").compareTo(a.getBalance()));
    }

    @Test void currentAccountCanUseOverdraftWithinLimit() throws Exception {
        Account a = new CurrentAccount("C2", "Dev", m("100"), m("300"));
        a.withdraw(m("350"));
        assertEquals(0, m("-250").compareTo(a.getBalance()));
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(m("51")));
    }

    @Test void successfulTransferUpdatesBothBalances() throws Exception {
        Account a = new CurrentAccount("C3", "A", m("500"), m("0"));
        Account b = new CurrentAccount("C4", "B", m("100"), m("0"));
        Account.transfer(a, b, m("150"));
        assertEquals(0, m("350").compareTo(a.getBalance()));
        assertEquals(0, m("250").compareTo(b.getBalance()));
    }

    @Test void failedTransferLeavesBothBalancesUnchanged() {
        Account a = new SavingsAccount("S3", "A", m("300"), m("100"), m("0.02"));
        Account b = new CurrentAccount("C5", "B", m("50"), m("0"));
        assertThrows(InsufficientFundsException.class, () -> Account.transfer(a, b, m("250")));
        assertEquals(0, m("300").compareTo(a.getBalance()));
        assertEquals(0, m("50").compareTo(b.getBalance()));
    }

    @Test void transactionHistoryRecordsOperations() {
        Account a = new CurrentAccount("C6", "Nia", m("100"), m("0"));
        a.deposit(m("20"));
        assertEquals(2, a.getTransactionHistory().size());
        assertEquals("DEPOSIT", a.getTransactionHistory().get(1).type());
        assertEquals(0, m("120").compareTo(a.getTransactionHistory().get(1).balanceAfter()));
    }
}
