package com.denys.erp_ligero_api.products.domain.port.out;

import com.denys.erp_ligero_api.products.domain.model.Product;

import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    Optional<Product> findByCode(String code);
    boolean existsByCode(String code);

}
