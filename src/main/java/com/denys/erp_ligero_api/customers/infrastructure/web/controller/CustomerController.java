package com.denys.erp_ligero_api.customers.infrastructure.web.controller;

import com.denys.erp_ligero_api.customers.application.command.CreateCustomerCommand;
import com.denys.erp_ligero_api.customers.application.command.UpdateCustomerCommand;
import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.domain.port.in.*;
import com.denys.erp_ligero_api.customers.infrastructure.web.dto.CreateCustomerRequest;
import com.denys.erp_ligero_api.customers.infrastructure.web.dto.CustomerResponse;
import com.denys.erp_ligero_api.customers.infrastructure.web.dto.UpdateCustomerRequest;
import com.denys.erp_ligero_api.customers.infrastructure.web.mapper.CustomerWebMapper;
import com.denys.erp_ligero_api.products.infrastructure.web.dto.PageResponse;
import com.denys.erp_ligero_api.shared.application.query.PageResult;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;
    private final GetCustomerUseCase getCustomerUseCase;
    private final ListCustomersUseCase listCustomersUseCase;
    private final DeactivateCustomerUseCase deactivateCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final CustomerWebMapper mapperResponse;

    public CustomerController(
            CreateCustomerUseCase createCustomerUseCase,
            GetCustomerUseCase getCustomerUseCase,
            ListCustomersUseCase listCustomersUseCase,
            DeactivateCustomerUseCase deactivateCustomerUseCase,
            UpdateCustomerUseCase updateCustomerUseCase,
            CustomerWebMapper mapperResponse
    ) {
        this.createCustomerUseCase = createCustomerUseCase;
        this.getCustomerUseCase = getCustomerUseCase;
        this.listCustomersUseCase = listCustomersUseCase;
        this.deactivateCustomerUseCase = deactivateCustomerUseCase;
        this.updateCustomerUseCase = updateCustomerUseCase;
        this.mapperResponse = mapperResponse;
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<CustomerResponse> create(@RequestBody CreateCustomerRequest request) {
        var created = createCustomerUseCase.create(new CreateCustomerCommand(
                request.name(),
                request.dni(),
                request.address(),
                request.phone()
        ));
        return ResponseEntity.ok(mapperResponse.toResponse(created));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(mapperResponse.toResponse(getCustomerUseCase.getById(id)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<PageResponse<CustomerResponse>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean asc,
            @RequestParam(required = false) Boolean active
    ) {
        PageResult<Customer> result =
                listCustomersUseCase.list(page, size, sortBy, asc, active);

        var items = result.items().stream().map(mapperResponse::toResponse).toList();

        return ResponseEntity.ok(new PageResponse<>(
                items,
                result.page(),
                result.size(),
                result.totalItems(),
                result.totalPages()
        ));
    }

    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<CustomerResponse> deactivate(@PathVariable Long id) {
        var updated = deactivateCustomerUseCase.deactivate(id);
        return ResponseEntity.ok(mapperResponse.toResponse(updated));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(
            @PathVariable Long id,
            @RequestBody UpdateCustomerRequest request
    ) {
        var updated = updateCustomerUseCase.update(new UpdateCustomerCommand(
                id,
                request.name(),
                request.dni(),
                request.address(),
                request.phone()
        ));

        return ResponseEntity.ok(mapperResponse.toResponse(updated));
    }

}