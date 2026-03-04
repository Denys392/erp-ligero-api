package com.denys.erp_ligero_api.sales.domain.model;

import java.math.BigDecimal;

public class SaleItem {
    private final Long productId;
    private final String productCode;
    private final String productName;
    private final BigDecimal unitPrice;
    private final int quantity;
    private final BigDecimal lineTotal;

    public SaleItem(Long productId, String productCode, String productName, BigDecimal unitPrice, int quantity) {
        if (productId == null) throw new IllegalArgumentException("Id del producto obligatorio");
        if (productCode == null || productCode.isBlank()) throw new IllegalArgumentException("Código del producto obligatorio");
        if (productName == null || productName.isBlank()) throw new IllegalArgumentException("Nombre del producto obligatorio");
        if (unitPrice == null || unitPrice.signum() < 0) throw new IllegalArgumentException("Precio unitario inválido");
        if (quantity <= 0) throw new IllegalArgumentException("Cantidad inválida inválida");

        this.productId = productId;
        this.productCode = productCode;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getProductId() { return productId; }
    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public BigDecimal getLineTotal() { return lineTotal; }
}