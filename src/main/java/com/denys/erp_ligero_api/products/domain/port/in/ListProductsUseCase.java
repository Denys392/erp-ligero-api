package com.denys.erp_ligero_api.products.domain.port.in;

import com.denys.erp_ligero_api.products.application.query.PageResult;
import com.denys.erp_ligero_api.products.domain.model.Product;

public interface ListProductsUseCase {
    PageResult<Product> list(int page, int size, String sortBy, boolean asc, Boolean active);
}