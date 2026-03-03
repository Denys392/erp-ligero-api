package com.denys.erp_ligero_api.customers.infrastructure.web.mapper;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.infrastructure.web.dto.CustomerResponse;
import org.springframework.stereotype.Component;

@Component
public class CustomerWebMapper {

    public CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getId(),
                c.getName(),
                c.getDni(),
                c.getAddress(),
                c.getPhone(),
                c.isActive()
        );
    }
}