package com.denys.erp_ligero_api.products.infrastructure.web.controller;

import com.denys.erp_ligero_api.products.application.command.AdjustStockCommand;
import com.denys.erp_ligero_api.products.application.command.CreateProductCommand;
import com.denys.erp_ligero_api.products.application.command.SetProductActiveCommand;
import com.denys.erp_ligero_api.products.domain.model.Product;
import com.denys.erp_ligero_api.products.domain.port.in.*;
import com.denys.erp_ligero_api.products.infrastructure.web.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final GetProductUseCase getProductUseCase;
    private final AdjustStockUseCase adjustStockUseCase;
    private final SetProductActiveUseCase setProductActiveUseCase;
    private final ListProductsUseCase listProductsUseCase;

    public ProductController(
            CreateProductUseCase createProductUseCase,
            GetProductUseCase getProductUseCase,
            AdjustStockUseCase adjustStockUseCase,
            SetProductActiveUseCase setProductActiveUseCase,
            ListProductsUseCase listProductsUseCase
    ) {
        this.createProductUseCase = createProductUseCase;
        this.getProductUseCase = getProductUseCase;
        this.adjustStockUseCase = adjustStockUseCase;
        this.setProductActiveUseCase = setProductActiveUseCase;
        this.listProductsUseCase = listProductsUseCase;
    }

    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody CreateProductRequest request) {
        boolean active = request.active() == null || request.active();

        var created = createProductUseCase.create(new CreateProductCommand(
                request.name(),
                request.description(),
                request.price(),
                request.stock(),
                request.category(),
                active
        ));

        return ResponseEntity.ok(toResponse(created));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(getProductUseCase.getById(id)));
    }

    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductResponse> adjustStock(
            @PathVariable Long id,
            @RequestBody AdjustStockRequest request
    ) {
        var updated = adjustStockUseCase.adjustStock(new AdjustStockCommand(id, request.quantityDelta()));
        return ResponseEntity.ok(toResponse(updated));
    }

    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    @PatchMapping("/{id}/active")
    public ResponseEntity<ProductResponse> setActive(
            @PathVariable Long id,
            @RequestBody SetProductActiveRequest request
    ) {
        var updated = setProductActiveUseCase.setActive(new SetProductActiveCommand(id, request.active()));
        return ResponseEntity.ok(toResponse(updated));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/code/{code}")
    public ResponseEntity<ProductResponse> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(
                toResponse(getProductUseCase.getByCode(code))
        );
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<PageResponse<ProductResponse>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean asc,
            @RequestParam(required = false) Boolean active
    ) {
        var result = listProductsUseCase.list(page, size, sortBy, asc, active);

        var items = result.items().stream().map(this::toResponse).toList();

        return ResponseEntity.ok(new PageResponse<>(
                items,
                result.page(),
                result.size(),
                result.totalItems(),
                result.totalPages()
        ));
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getCode(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getCategory(),
                p.isActive()
        );
    }
}