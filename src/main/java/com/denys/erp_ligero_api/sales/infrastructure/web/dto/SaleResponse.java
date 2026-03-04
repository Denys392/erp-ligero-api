package com.denys.erp_ligero_api.sales.infrastructure.web.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record SaleResponse(
        Long id,
        String receiptNumber,
        Long customerId,
        String customerName,
        Long sellerUserId,
        Instant createdAt,
        List<Item> items,
        BigDecimal total
) {
    public record Item(
            Long productId,
            String productCode,
            String productName,
            BigDecimal unitPrice,
            int quantity,
            BigDecimal lineTotal
    ) {
    }
}