package com.denys.erp_ligero_api.sales.domain.port.in;

import com.denys.erp_ligero_api.sales.application.command.CreateSaleCommand;
import com.denys.erp_ligero_api.sales.domain.model.Sale;

public interface CreateSaleUseCase {
    Sale create(CreateSaleCommand command);
}