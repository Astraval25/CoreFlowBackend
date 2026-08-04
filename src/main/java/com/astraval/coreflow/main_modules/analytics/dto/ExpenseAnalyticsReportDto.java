package com.astraval.coreflow.main_modules.analytics.dto;

public record ExpenseAnalyticsReportDto(
        Long expenseId,
        String expenseDate,
        Long accountId,
        String accountName,
        String accountType,
        String partyType,
        Long partyId,
        String partyName,
        String paymentMode,
        String invoiceNo,
        Double signedAmount,
        Double expenseAmount,
        Double savingsAmount) {
}
