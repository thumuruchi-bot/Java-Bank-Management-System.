package com.example.bank;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(LocalDateTime date, String type, BigDecimal amount,
                          BigDecimal balanceAfter) { }
