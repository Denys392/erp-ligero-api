package com.denys.erp_ligero_api.customers.application.service;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.domain.port.in.ListCustomersUseCase;
import com.denys.erp_ligero_api.customers.domain.port.out.CustomerQueryRepository;
import com.denys.erp_ligero_api.shared.application.query.PageResult;
import org.springframework.stereotype.Service;

@Service
public class CustomerQueryService implements ListCustomersUseCase {

    private final CustomerQueryRepository queryRepository;

    public CustomerQueryService(CustomerQueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @Override
    public PageResult<Customer> list(int page, int size, String sortBy, boolean asc, Boolean active) {
        return queryRepository.findPage(page, size, sortBy, asc, active);
    }
}