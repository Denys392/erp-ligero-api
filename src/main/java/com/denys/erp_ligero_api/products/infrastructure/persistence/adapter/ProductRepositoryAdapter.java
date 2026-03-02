package com.denys.erp_ligero_api.products.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.products.domain.model.Product;
import com.denys.erp_ligero_api.products.domain.port.out.ProductRepository;
import com.denys.erp_ligero_api.products.infrastructure.persistence.entity.ProductEntity;
import com.denys.erp_ligero_api.products.infrastructure.persistence.repository.ProductJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProductRepositoryAdapter implements ProductRepository {

    private final ProductJpaRepository repository;

    public ProductRepositoryAdapter(ProductJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product save(Product product) {
        ProductEntity saved = repository.save(toEntity(product));
        return toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Product> findByCode(String code) {
        return repository.findByCode(code).map(this::toDomain);
    }

    @Override
    public boolean existsByCode(String code) {
        return repository.existsByCode(code);
    }

    private ProductEntity toEntity(Product p) {
        return new ProductEntity(
                p.getId(),
                p.getName(),
                p.getCode(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getCategory(),
                p.isActive()
        );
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