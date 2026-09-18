package com.astraval.coreflow.main_modules.analytics.dto;

public record PartyItemReportDto(
        Long partyId,
        String partyName,
        Long itemId,
        String itemName,
        Double totalQuantity,
        Double totalAmount,
        Long orderCount,
        Double rate) {
}
