package com.denys.erp_ligero_api.sales.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import com.denys.erp_ligero_api.customers.domain.port.out.CustomerRepository;
import com.denys.erp_ligero_api.products.domain.port.out.ProductRepository;
import com.denys.erp_ligero_api.sales.application.command.CreateSaleCommand;
import com.denys.erp_ligero_api.sales.domain.model.Sale;
import com.denys.erp_ligero_api.sales.domain.model.SaleItem;
import com.denys.erp_ligero_api.sales.domain.port.in.CreateSaleUseCase;
import com.denys.erp_ligero_api.sales.domain.port.in.GetSaleByReceiptUseCase;
import com.denys.erp_ligero_api.sales.domain.port.in.GetSaleUseCase;
import com.denys.erp_ligero_api.sales.domain.port.out.ReceiptNumberGenerator;
import com.denys.erp_ligero_api.sales.domain.port.out.SaleRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.NoSuchElementException;

@Service
public class SaleApplicationService implements CreateSaleUseCase, GetSaleUseCase, GetSaleByReceiptUseCase {

    private final SaleRepository saleRepository;
    private final ReceiptNumberGenerator receiptNumberGenerator;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final CurrentUserProvider currentUserProvider;

    public SaleApplicationService(
            SaleRepository saleRepository,
            ReceiptNumberGenerator receiptNumberGenerator,
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            CurrentUserProvider currentUserProvider
    ) {
        this.saleRepository = saleRepository;
        this.receiptNumberGenerator = receiptNumberGenerator;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.currentUserProvider = currentUserProvider;
    }

    @Override
    public Sale create(CreateSaleCommand command) {
        requireSellerRole();

        var actor = currentUserProvider.currentUser();

        var customer = customerRepository.findById(command.customerId())
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
        if (!customer.isActive()) {
            throw new IllegalStateException("Cliente inactivo");
        }

        if (command.items() == null || command.items().isEmpty()) {
            throw new IllegalArgumentException("items obligatorio");
        }

        var items = new ArrayList<SaleItem>();

        for (var it : command.items()) {
            var product = productRepository.findById(it.productId())
                    .orElseThrow(() -> new NoSuchElementException("Producto no encontrado: " + it.productId()));

            if (!product.isActive()) {
                throw new IllegalStateException("Producto inactivo: " + product.getId());
            }

            product.decreaseStock(it.quantity());
            productRepository.save(product);

            items.add(new SaleItem(
                    product.getId(),
                    product.getCode(),
                    product.getName(),
                    product.getPrice(),
                    it.quantity()
            ));
        }

        String receipt = receiptNumberGenerator.nextReceiptNumber();

        Sale sale = new Sale(
                null,
                receipt,
                customer.getId(),
                customer.getName(),
                actor.id(),
                Instant.now(),
                items
        );

        return saleRepository.save(sale);
    }

    @Override
    public Sale getByReceiptNumber(String receiptNumber) {
        requireSellerRole();
        return saleRepository.findByReceiptNumber(receiptNumber)
                .orElseThrow(() -> new NoSuchElementException("Venta no encontrada"));
    }

    @Override
    public Sale getById(Long id) {
        requireSellerRole();
        return saleRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Venta no encontrada"));
    }

    private void requireSellerRole() {
        var actor = currentUserProvider.currentUser();
        boolean ok = actor.hasRole("ROLE_EMPLOYED") || actor.hasRole("ROLE_OWNER") || actor.hasRole("ROLE_ADMIN");
        if (!ok) throw new SecurityException("No tienes permisos para vender");
        if (actor.id() == null) throw new SecurityException("Token inválido (sin userId)");
    }
}