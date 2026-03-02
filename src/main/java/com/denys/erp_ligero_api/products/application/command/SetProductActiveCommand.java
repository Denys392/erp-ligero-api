package com.denys.erp_ligero_api.products.application.command;

public record SetProductActiveCommand(Long productId, boolean active) {}