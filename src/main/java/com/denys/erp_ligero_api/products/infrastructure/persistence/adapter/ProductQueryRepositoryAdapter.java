package com.denys.erp_ligero_api.products.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.products.application.query.PageResult;
import com.denys.erp_ligero_api.products.domain.model.Product;
import com.denys.erp_ligero_api.products.domain.port.out.ProductQueryRepository;
import com.denys.erp_ligero_api.products.infrastructure.persistence.entity.ProductEntity;
import com.denys.erp_ligero_api.products.infrastructure.persistence.repository.ProductJpaRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductQueryRepositoryAdapter implements ProductQueryRepository {

    private final ProductJpaRepository repository;

    public ProductQueryRepositoryAdapter(ProductJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PageResult<Product> findPage(int page, int size, String sortBy, boolean asc, Boolean active) {
        Sort sort = Sort.by(asc ? Sort.Direction.ASC : Sort.Direction.DESC, sortBy == null ? "id" : sortBy);
        Pageable pageable = PageRequest.of(Math.max(page, 0), clamp(size, 1, 200), sort);

        Page<ProductEntity> result = (active == null)
                ? repository.findAll(pageable)
                : repository.findAllByActive(active, pageable);

        List<Product> items = result.getContent().stream().map(this::toDomain).toList();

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

    private Product toDomain(ProductEntity e) {
        return new Product(
                e.getId(),
                e.getName(),
                e.getCode(),
                e.getDescription(),
                e.getPrice(),
                e.getStock(),
                e.getCategory(),
                e.isActive()
        );
    }
}