package com.denys.erp_ligero_api.products.application.command;

import java.math.BigDecimal;

public record CreateProductCommand(
        String name,
        String description,
        BigDecimal price,
        int stock,
        String category,
        boolean active
) {}