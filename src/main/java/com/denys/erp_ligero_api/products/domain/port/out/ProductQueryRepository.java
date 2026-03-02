package com.denys.erp_ligero_api.products.domain.port.out;

import com.denys.erp_ligero_api.products.application.query.PageResult;
import com.denys.erp_ligero_api.products.domain.model.Product;

public interface ProductQueryRepository {
    PageResult<Product> findPage(int page, int size, String sortBy, boolean asc, Boolean active);
}