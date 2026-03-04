package com.denys.erp_ligero_api.sales.application.command;

import java.util.List;

public record CreateSaleCommand(
        Long customerId,
        List<Item> items
) {
    public record Item(Long productId, int quantity) {}
}