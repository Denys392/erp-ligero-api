package com.denys.erp_ligero_api.products.infrastructure.web.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        String code,
        String description,
        BigDecimal price,
        int stock,
        String category,
        boolean active
) {}