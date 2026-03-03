package com.denys.erp_ligero_api.customers.domain.port.in;

import com.denys.erp_ligero_api.customers.application.command.UpdateCustomerCommand;
import com.denys.erp_ligero_api.customers.domain.model.Customer;

public interface UpdateCustomerUseCase {
    Customer update(UpdateCustomerCommand command);
}