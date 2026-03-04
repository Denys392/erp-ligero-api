package com.denys.erp_ligero_api.sales.domain.port.in;

import com.denys.erp_ligero_api.sales.domain.model.Sale;

public interface GetSaleUseCase {
    Sale getById(Long id);
}