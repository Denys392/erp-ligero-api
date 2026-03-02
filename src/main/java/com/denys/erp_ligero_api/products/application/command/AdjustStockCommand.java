package com.denys.erp_ligero_api.products.application.command;

public record AdjustStockCommand(Long productId, int quantityDelta) {

}