package com.denys.erp_ligero_api.products.domain.port.in;

import com.denys.erp_ligero_api.products.domain.model.Product;

public interface GetProductUseCase {
    Product getById(Long id);
    Product getByCode(String code);
}