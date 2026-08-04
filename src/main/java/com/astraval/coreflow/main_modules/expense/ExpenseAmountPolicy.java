package com.astraval.coreflow.main_modules.expense;

import java.math.BigDecimal;

/** Applies the accounting sign convention used by expenses and reports. */
public final class ExpenseAmountPolicy {

    private ExpenseAmountPolicy() {
    }

    public static BigDecimal normalize(String accountType, BigDecimal amount) {
        String normalizedType = ExpenseAccountTypes.normalize(accountType);
        if (normalizedType == null) {
            throw new RuntimeException(ExpenseAccountTypes.validTypesMessage());
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) == 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        BigDecimal magnitude = amount.abs();
        return "Savings".equals(normalizedType) ? magnitude.negate() : magnitude;
    }
}
