package com.denys.erp_ligero_api.sales.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public record SaleSummary(
        Long id,
        String receiptNumber,
        Long customerId,
        String customerName,
        Long sellerUserId,
        Instant createdAt,
        BigDecimal total
) {}