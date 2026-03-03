package com.denys.erp_ligero_api.customers.domain.port.out;

import com.denys.erp_ligero_api.customers.domain.model.Customer;

import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(Long id);
    Optional<Customer> findByDni(String dni);
    boolean existsByDni(String dni);
}