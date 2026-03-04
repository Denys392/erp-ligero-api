package com.denys.erp_ligero_api.sales.domain.port.in;

import com.denys.erp_ligero_api.sales.domain.model.SaleSummary;
import com.denys.erp_ligero_api.shared.application.query.PageResult;

public interface ListSalesUseCase {
    PageResult<SaleSummary> list(int page, int size, String sortBy, boolean asc);
}