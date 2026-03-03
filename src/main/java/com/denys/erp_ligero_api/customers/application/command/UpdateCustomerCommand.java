package com.denys.erp_ligero_api.customers.application.command;

public record UpdateCustomerCommand(
        Long id,
        String name,
        String dni,
        String address,
        String phone
) {}