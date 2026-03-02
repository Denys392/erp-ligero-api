package com.denys.erp_ligero_api.products.domain.port.in;

import com.denys.erp_ligero_api.products.application.command.CreateProductCommand;
import com.denys.erp_ligero_api.products.domain.model.Product;

public interface CreateProductUseCase {
    Product create(CreateProductCommand command);
}
