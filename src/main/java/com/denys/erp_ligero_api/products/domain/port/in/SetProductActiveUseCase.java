package com.denys.erp_ligero_api.products.domain.port.in;

import com.denys.erp_ligero_api.products.application.command.SetProductActiveCommand;
import com.denys.erp_ligero_api.products.domain.model.Product;

public interface SetProductActiveUseCase {
    Product setActive(SetProductActiveCommand command);
}