package com.denys.erp_ligero_api.products.domain.port.in;

import com.denys.erp_ligero_api.products.application.command.AdjustStockCommand;
import com.denys.erp_ligero_api.products.domain.model.Product;

public interface AdjustStockUseCase {
    Product adjustStock(AdjustStockCommand command);
}