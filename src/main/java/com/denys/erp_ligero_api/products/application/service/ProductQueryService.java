package com.denys.erp_ligero_api.products.application.service;

import com.denys.erp_ligero_api.products.application.query.PageResult;
import com.denys.erp_ligero_api.products.domain.model.Product;
import com.denys.erp_ligero_api.products.domain.port.in.ListProductsUseCase;
import com.denys.erp_ligero_api.products.domain.port.out.ProductQueryRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductQueryService implements ListProductsUseCase {

    private final ProductQueryRepository queryRepository;

    public ProductQueryService(ProductQueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @Override
    public PageResult<Product> list(int page, int size, String sortBy, boolean asc, Boolean active) {
        return queryRepository.findPage(page, size, sortBy, asc, active);
    }
}