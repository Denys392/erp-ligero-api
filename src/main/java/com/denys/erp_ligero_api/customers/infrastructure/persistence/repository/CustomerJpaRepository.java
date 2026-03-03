package com.denys.erp_ligero_api.customers.infrastructure.persistence.repository;

import com.denys.erp_ligero_api.customers.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, Long> {
    Optional<CustomerEntity> findByDni(String dni);
    boolean existsByDni(String dni);
    Page<CustomerEntity> findAllByActive(boolean active, Pageable pageable);
}