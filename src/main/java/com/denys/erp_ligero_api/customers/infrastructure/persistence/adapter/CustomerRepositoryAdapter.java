package com.denys.erp_ligero_api.customers.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.domain.port.out.CustomerRepository;
import com.denys.erp_ligero_api.customers.infrastructure.persistence.entity.CustomerEntity;
import com.denys.erp_ligero_api.customers.infrastructure.persistence.repository.CustomerJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final CustomerJpaRepository repository;

    public CustomerRepositoryAdapter(CustomerJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer save(Customer customer) {
        CustomerEntity saved = repository.save(toEntity(customer));
        return toDomain(saved);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Customer> findByDni(String dni) {
        return repository.findByDni(dni).map(this::toDomain);
    }

    @Override
    public boolean existsByDni(String dni) {
        return repository.existsByDni(dni);
    }

    private CustomerEntity toEntity(Customer c) {
        return new CustomerEntity(
                c.getId(),
                c.getName(),
                c.getDni(),
                c.getAddress(),
                c.getPhone(),
                c.isActive()
        );
    }

    private Customer toDomain(CustomerEntity e) {
        Customer c = new Customer(e.getId(), e.getName(), e.getDni());
        if (e.getAddress() != null) c.assignAddress(e.getAddress());
        if (e.getPhone() != null) c.assignPhone(e.getPhone());
        if (!e.isActive()) c.deactivate();
        return c;
    }
}