package com.astraval.coreflow.main_modules.expense;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class ExpenseAmountPolicyTest {

    @Test
    void expenseIsAlwaysStoredAsPositive() {
        assertEquals(new BigDecimal("125.50"),
                ExpenseAmountPolicy.normalize("Expense", new BigDecimal("-125.50")));
    }

    @Test
    void savingsIsAlwaysStoredAsNegative() {
        assertEquals(new BigDecimal("-125.50"),
                ExpenseAmountPolicy.normalize("Savings", new BigDecimal("125.50")));
    }

    @Test
    void zeroAmountIsRejected() {
        assertThrows(RuntimeException.class,
                () -> ExpenseAmountPolicy.normalize("Expense", BigDecimal.ZERO));
    }

    @Test
    void unsupportedAccountTypeIsRejected() {
        assertThrows(RuntimeException.class,
                () -> ExpenseAmountPolicy.normalize("Earning", BigDecimal.ONE));
    }
}
