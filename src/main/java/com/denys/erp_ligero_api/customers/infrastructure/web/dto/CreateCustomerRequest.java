package com.denys.erp_ligero_api.customers.infrastructure.web.dto;

public record CreateCustomerRequest(
        String name,
        String dni,
        String address,
        String phone
) {}