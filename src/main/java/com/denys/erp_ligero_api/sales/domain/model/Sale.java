package com.denys.erp_ligero_api.sales.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class Sale {
    private final Long id;
    private final String receiptNumber;

    private final Long customerId;
    private final String customerName;

    private final Long sellerUserId;

    private final Instant createdAt;
    private final List<SaleItem> items;
    private final BigDecimal total;

    public Sale(
            Long id,
            String receiptNumber,
            Long customerId,
            String customerName,
            Long sellerUserId,
            Instant createdAt,
            List<SaleItem> items
    ) {
        if (receiptNumber == null || receiptNumber.isBlank()) throw new IllegalArgumentException("receiptNumber obligatorio");
        if (customerId == null) throw new IllegalArgumentException("Id del cliente obligatorio");
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("customerName obligatorio");
        if (sellerUserId == null) throw new IllegalArgumentException("Id del vendedor obligatorio");
        if (createdAt == null) throw new IllegalArgumentException("Fecha de creación obligatorio");
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Items obligatorio");

        this.id = id;
        this.receiptNumber = receiptNumber;
        this.customerId = customerId;
        this.customerName = customerName;
        this.sellerUserId = sellerUserId;
        this.createdAt = createdAt;
        this.items = List.copyOf(items);
        this.total = items.stream().map(SaleItem::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Long getId() { return id; }
    public String getReceiptNumber() { return receiptNumber; }
    public Long getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public Long getSellerUserId() { return sellerUserId; }
    public Instant getCreatedAt() { return createdAt; }
    public List<SaleItem> getItems() { return items; }
    public BigDecimal getTotal() { return total; }
}