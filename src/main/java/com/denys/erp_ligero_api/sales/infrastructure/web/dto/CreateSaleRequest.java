package com.denys.erp_ligero_api.sales.infrastructure.web.dto;

import java.util.List;

public record CreateSaleRequest(
        Long customerId,
        List<Item> items
) {
    public record Item(Long productId, int quantity) {
    }
}