package com.denys.erp_ligero_api.sales.infrastructure.persistence.repository;

import com.denys.erp_ligero_api.sales.infrastructure.persistence.entity.SaleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SaleJpaRepository extends JpaRepository<SaleEntity, Long> {

    Page<SaleSummaryProjection> findAllProjectedBy(Pageable pageable);

    @EntityGraph(attributePaths = "items")
    Optional<SaleEntity> findWithItemsById(Long id);

    @EntityGraph(attributePaths = "items")
    Optional<SaleEntity> findWithItemsByReceiptNumber(String receiptNumber);

    Page<SaleSummaryProjection> findAllProjectedByReceiptNumberContainingIgnoreCase(String receiptNumber, Pageable pageable);
}