package com.astraval.coreflow.main_modules.analytics.dto;

public record WorkLogAnalyticsReportDto(
        Long workLogId,
        String logDate,
        Long employeeId,
        String employeeCode,
        String employeeName,
        Long workDefinitionId,
        String workCode,
        String workName,
        String unit,
        Double quantity,
        Double rate,
        Double amount,
        String status) {
}
