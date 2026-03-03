package com.denys.erp_ligero_api.customers.domain.port.in;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.shared.application.query.PageResult;

public interface ListCustomersUseCase {
    PageResult<Customer> list(int page, int size, String sortBy, boolean asc, Boolean active);
}