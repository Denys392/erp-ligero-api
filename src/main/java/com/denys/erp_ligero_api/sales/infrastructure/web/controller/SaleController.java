package com.denys.erp_ligero_api.sales.infrastructure.web.controller;

import com.denys.erp_ligero_api.products.infrastructure.web.dto.PageResponse;
import com.denys.erp_ligero_api.sales.application.command.CreateSaleCommand;
import com.denys.erp_ligero_api.sales.domain.port.in.CreateSaleUseCase;
import com.denys.erp_ligero_api.sales.domain.port.in.GetSaleByReceiptUseCase;
import com.denys.erp_ligero_api.sales.domain.port.in.GetSaleUseCase;
import com.denys.erp_ligero_api.sales.domain.port.in.ListSalesUseCase;
import com.denys.erp_ligero_api.sales.infrastructure.web.dto.CreateSaleRequest;
import com.denys.erp_ligero_api.sales.infrastructure.web.dto.SaleResponse;
import com.denys.erp_ligero_api.sales.infrastructure.web.dto.SaleSummaryResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final CreateSaleUseCase createSaleUseCase;
    private final GetSaleUseCase getSaleUseCase;
    private final ListSalesUseCase listSalesUseCase;
    private final GetSaleByReceiptUseCase getSaleByReceiptUseCase;

    public SaleController(
            CreateSaleUseCase createSaleUseCase,
            GetSaleUseCase getSaleUseCase,
            ListSalesUseCase listSalesUseCase,
            GetSaleByReceiptUseCase getSaleByReceiptUseCase
    ) {
        this.createSaleUseCase = createSaleUseCase;
        this.getSaleUseCase = getSaleUseCase;
        this.listSalesUseCase = listSalesUseCase;
        this.getSaleByReceiptUseCase = getSaleByReceiptUseCase;
    }

    @PreAuthorize("hasAnyRole('EMPLOYED','OWNER','ADMIN')")
    @PostMapping
    public ResponseEntity<SaleResponse> create(@RequestBody CreateSaleRequest request) {
        var cmd = new CreateSaleCommand(
                request.customerId(),
                request.items().stream().map(i -> new CreateSaleCommand.Item(i.productId(), i.quantity())).toList()
        );

        var sale = createSaleUseCase.create(cmd);
        return ResponseEntity.ok(toResponse(sale));
    }

    @PreAuthorize("hasAnyRole('EMPLOYED','OWNER','ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<SaleResponse> getById(@PathVariable Long id) {
        var sale = getSaleUseCase.getById(id);
        return ResponseEntity.ok(toResponse(sale));
    }

    @PreAuthorize("hasAnyRole('EMPLOYED','OWNER','ADMIN')")
    @GetMapping("/by-receipt/{receiptNumber}")
    public ResponseEntity<com.denys.erp_ligero_api.sales.infrastructure.web.dto.SaleResponse> getByReceipt(
            @PathVariable String receiptNumber
    ) {
        var sale = getSaleByReceiptUseCase.getByReceiptNumber(receiptNumber);
        return ResponseEntity.ok(toResponse(sale));
    }

    @PreAuthorize("hasAnyRole('EMPLOYED','OWNER','ADMIN')")
    @GetMapping
    public ResponseEntity<PageResponse<SaleSummaryResponse>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "false") boolean asc
    ) {
        var result = listSalesUseCase.list(page, size, sortBy, asc);

        var items = result.items().stream()
                .map(s -> new SaleSummaryResponse(
                        s.id(),
                        s.receiptNumber(),
                        s.customerId(),
                        s.customerName(),
                        s.sellerUserId(),
                        s.createdAt(),
                        s.total()
                ))
                .toList();

        return ResponseEntity.ok(new PageResponse<>(
                items,
                result.page(),
                result.size(),
                result.totalItems(),
                result.totalPages()
        ));
    }

    private SaleResponse toResponse(com.denys.erp_ligero_api.sales.domain.model.Sale s) {
        var items = s.getItems().stream().map(it -> new SaleResponse.Item(
                it.getProductId(),
                it.getProductCode(),
                it.getProductName(),
                it.getUnitPrice(),
                it.getQuantity(),
                it.getLineTotal()
        )).toList();

        return new SaleResponse(
                s.getId(),
                s.getReceiptNumber(),
                s.getCustomerId(),
                s.getCustomerName(),
                s.getSellerUserId(),
                s.getCreatedAt(),
                items,
                s.getTotal()
        );
    }
}