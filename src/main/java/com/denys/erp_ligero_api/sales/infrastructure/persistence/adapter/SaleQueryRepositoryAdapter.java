package com.denys.erp_ligero_api.sales.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.sales.domain.model.SaleSummary;
import com.denys.erp_ligero_api.sales.domain.port.out.SaleQueryRepository;
import com.denys.erp_ligero_api.sales.infrastructure.persistence.repository.SaleJpaRepository;
import com.denys.erp_ligero_api.shared.application.query.PageResult;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;

@Repository
public class SaleQueryRepositoryAdapter implements SaleQueryRepository {

    private final SaleJpaRepository repository;

    public SaleQueryRepositoryAdapter(SaleJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PageResult<SaleSummary> findPage(int page, int size, String sortBy, boolean asc) {
        Sort sort = Sort.by(asc ? Sort.Direction.ASC : Sort.Direction.DESC, sortBy == null ? "createdAt" : sortBy);
        Pageable pageable = PageRequest.of(Math.max(page, 0), clamp(size, 1, 200), sort);

        var result = repository.findAllProjectedBy(pageable);

        var items = result.getContent().stream()
                .map(p -> new SaleSummary(
                        p.getId(),
                        p.getReceiptNumber(),
                        p.getCustomerId(),
                        p.getCustomerName(),
                        p.getSellerUserId(),
                        p.getCreatedAt(),
                        p.getTotal()
                ))
                .toList();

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
}