package com.denys.erp_ligero_api.sales.infrastructure.persistence.repository;

import java.math.BigDecimal;
import java.time.Instant;

public interface SaleSummaryProjection {
    Long getId();

    String getReceiptNumber();

    Long getCustomerId();

    String getCustomerName();

    Long getSellerUserId();

    Instant getCreatedAt();

    BigDecimal getTotal();
}