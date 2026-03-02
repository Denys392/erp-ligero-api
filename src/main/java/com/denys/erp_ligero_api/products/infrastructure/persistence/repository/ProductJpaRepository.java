package com.denys.erp_ligero_api.products.infrastructure.persistence.repository;

import com.denys.erp_ligero_api.products.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {
    Optional<ProductEntity> findByCode(String code);
    boolean existsByCode(String code);
    Page<ProductEntity> findAllByActive(boolean active, Pageable pageable);
}