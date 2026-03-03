package com.denys.erp_ligero_api.customers.application.command;

public record CreateCustomerCommand(
        String name,
        String dni,
        String address,
        String phone
) {}