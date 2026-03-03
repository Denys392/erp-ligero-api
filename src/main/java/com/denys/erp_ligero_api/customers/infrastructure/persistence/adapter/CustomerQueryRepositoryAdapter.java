package com.denys.erp_ligero_api.customers.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.domain.port.out.CustomerQueryRepository;
import com.denys.erp_ligero_api.customers.infrastructure.persistence.entity.CustomerEntity;
import com.denys.erp_ligero_api.customers.infrastructure.persistence.repository.CustomerJpaRepository;
import com.denys.erp_ligero_api.shared.application.query.PageResult;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerQueryRepositoryAdapter implements CustomerQueryRepository {

    private final CustomerJpaRepository repository;

    public CustomerQueryRepositoryAdapter(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PageResult<Customer> findPage(int page, int size, String sortBy, boolean asc, Boolean active) {
        Sort sort = Sort.by(asc ? Sort.Direction.ASC : Sort.Direction.DESC, sortBy == null ? "id" : sortBy);
        Pageable pageable = PageRequest.of(Math.max(page, 0), clamp(size, 1, 200), sort);

        Page<CustomerEntity> result = (active == null)
                ? repository.findAll(pageable)
                : repository.findAllByActive(active, pageable);

        List<Customer> items = result.getContent().stream().map(this::toDomain).toList();

        return new PageResult<>(
                items,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private Customer toDomain(CustomerEntity e) {
        Customer c = new Customer(e.getId(), e.getName(), e.getDni());
        if (e.getAddress() != null) c.assignAddress(e.getAddress());
        if (e.getPhone() != null) c.assignPhone(e.getPhone());
        if (!e.isActive()) c.deactivate();
        return c;
    }
}