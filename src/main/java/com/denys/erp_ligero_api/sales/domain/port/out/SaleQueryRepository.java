package com.denys.erp_ligero_api.sales.domain.port.out;

import com.denys.erp_ligero_api.sales.domain.model.SaleSummary;
import com.denys.erp_ligero_api.shared.application.query.PageResult;

public interface SaleQueryRepository {
    PageResult<SaleSummary> findPage(int page, int size, String sortBy, boolean asc);
}