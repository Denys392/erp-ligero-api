package com.denys.erp_ligero_api.customers.infrastructure.web.dto;

public record CustomerResponse(
        Long id,
        String name,
        String dni,
        String address,
        String phone,
        boolean active
) {}