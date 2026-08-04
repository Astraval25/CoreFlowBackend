package com.astraval.coreflow.main_modules.analytics.dto;

public record LeaveAnalyticsReportDto(
        Long employeeId,
        String employeeCode,
        String employeeName,
        String leaveCategory,
        String leaveType,
        String status,
        Long leaveCount,
        Double leaveDays) {
}
