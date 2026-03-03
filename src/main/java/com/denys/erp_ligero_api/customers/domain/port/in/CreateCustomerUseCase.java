package com.denys.erp_ligero_api.customers.domain.port.in;

import com.denys.erp_ligero_api.customers.application.command.CreateCustomerCommand;
import com.denys.erp_ligero_api.customers.domain.model.Customer;

public interface CreateCustomerUseCase {
    Customer create(CreateCustomerCommand command);
}