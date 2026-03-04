package com.denys.erp_ligero_api.sales.infrastructure.web.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record SaleSummaryResponse(
        Long id,
        String receiptNumber,
        Long customerId,
        String customerName,
        Long sellerUserId,
        Instant createdAt,
        BigDecimal total
) {
}