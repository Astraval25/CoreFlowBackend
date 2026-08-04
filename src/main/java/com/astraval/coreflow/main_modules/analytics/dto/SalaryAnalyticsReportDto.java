package com.astraval.coreflow.main_modules.analytics.dto;

public record SalaryAnalyticsReportDto(
        Long salaryPeriodId,
        Long employeeId,
        String employeeCode,
        String employeeName,
        String period,
        String fromDate,
        String toDate,
        String salaryType,
        Double grossAmount,
        Double deductionAmount,
        Double netAmount,
        Double paidAmount,
        Double balanceAmount,
        String status) {
}
