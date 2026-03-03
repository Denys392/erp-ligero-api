package com.denys.erp_ligero_api.customers.domain.port.out;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.shared.application.query.PageResult;

public interface CustomerQueryRepository {
    PageResult<Customer> findPage(int page, int size, String sortBy, boolean asc, Boolean active);
}