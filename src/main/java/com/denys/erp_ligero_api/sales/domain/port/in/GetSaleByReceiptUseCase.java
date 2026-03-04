package com.denys.erp_ligero_api.sales.domain.port.in;

import com.denys.erp_ligero_api.sales.domain.model.Sale;

public interface GetSaleByReceiptUseCase {
    Sale getByReceiptNumber(String receiptNumber);
}