package com.denys.erp_ligero_api.products.infrastructure.web.dto;

import java.math.BigDecimal;

public record CreateProductRequest(
        String name,
        String description,
        BigDecimal price,
        int stock,
        String category,
        Boolean active
) {}