package com.astraval.coreflow.main_modules.analytics.dto;

public record WorkItemAnalyticsReportDto(
        Long workDefinitionId,
        String workCode,
        String workName,
        String unit,
        Long logCount,
        Double totalQuantity,
        Double totalAmount,
        Long employeeCount) {
}
