package com.denys.erp_ligero_api.customers.domain.port.in;

import com.denys.erp_ligero_api.customers.domain.model.Customer;

public interface GetCustomerUseCase {
    Customer getById(Long id);
}