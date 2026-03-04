package com.denys.erp_ligero_api.sales.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import com.denys.erp_ligero_api.sales.domain.model.SaleSummary;
import com.denys.erp_ligero_api.sales.domain.port.in.ListSalesUseCase;
import com.denys.erp_ligero_api.sales.domain.port.out.SaleQueryRepository;
import com.denys.erp_ligero_api.shared.application.query.PageResult;
import org.springframework.stereotype.Service;

@Service
public class SaleQueryService implements ListSalesUseCase {

    private final SaleQueryRepository queryRepository;
    private final CurrentUserProvider currentUserProvider;

    public SaleQueryService(SaleQueryRepository queryRepository, CurrentUserProvider currentUserProvider) {
        this.queryRepository = queryRepository;
        this.currentUserProvider = currentUserProvider;
    }

    @Override
    public PageResult<SaleSummary> list(int page, int size, String sortBy, boolean asc) {
        var actor = currentUserProvider.currentUser();
        boolean ok = actor.hasRole("ROLE_EMPLOYED") || actor.hasRole("ROLE_OWNER") || actor.hasRole("ROLE_ADMIN");
        if (!ok) throw new SecurityException("No tienes permisos para ver ventas");

        return queryRepository.findPage(page, size, sortBy, asc);
    }
}