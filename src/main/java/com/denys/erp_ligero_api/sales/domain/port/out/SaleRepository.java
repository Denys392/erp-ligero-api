package com.denys.erp_ligero_api.sales.domain.port.out;

import com.denys.erp_ligero_api.sales.domain.model.Sale;

import java.util.Optional;

public interface SaleRepository {
    Sale save(Sale sale);
    Optional<Sale> findById(Long id);
    Optional<Sale> findByReceiptNumber(String receiptNumber);
}