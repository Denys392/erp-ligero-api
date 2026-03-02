package com.denys.erp_ligero_api.products.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import com.denys.erp_ligero_api.products.application.command.AdjustStockCommand;
import com.denys.erp_ligero_api.products.application.command.CreateProductCommand;
import com.denys.erp_ligero_api.products.application.command.SetProductActiveCommand;
import com.denys.erp_ligero_api.products.domain.model.Product;
import com.denys.erp_ligero_api.products.domain.port.in.AdjustStockUseCase;
import com.denys.erp_ligero_api.products.domain.port.in.CreateProductUseCase;
import com.denys.erp_ligero_api.products.domain.port.in.GetProductUseCase;
import com.denys.erp_ligero_api.products.domain.port.in.SetProductActiveUseCase;
import com.denys.erp_ligero_api.products.domain.port.out.ProductCodeGenerator;
import com.denys.erp_ligero_api.products.domain.port.out.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class ProductApplicationService implements
        CreateProductUseCase,
        GetProductUseCase,
        AdjustStockUseCase,
        SetProductActiveUseCase {

    private final ProductRepository productRepository;
    private final CurrentUserProvider currentUserProvider;
    private final ProductCodeGenerator productCodeGenerator;

    public ProductApplicationService(ProductRepository productRepository, CurrentUserProvider currentUserProvider, ProductCodeGenerator productCodeGenerator) {
        this.productRepository = productRepository;
        this.currentUserProvider = currentUserProvider;
        this.productCodeGenerator = productCodeGenerator;
    }

    @Override
    public Product create(CreateProductCommand command) {
        requireOwnerOrAdmin();

        String code = productCodeGenerator.generate(command.category());

        if (productRepository.existsByCode(code)) {
            throw new IllegalStateException("Colisión de código, reintente");
        }

        Product product = new Product(
                null,
                command.name(),
                code,
                command.description(),
                command.price(),
                command.stock(),
                command.category(),
                command.active()
        );

        return productRepository.save(product);
    }

    @Override
    public Product getByCode(String code) {
        return productRepository.findByCode(code)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));
    }

    @Override
    public Product adjustStock(AdjustStockCommand command) {
        requireOwnerOrAdmin();

        Product product = productRepository.findById(command.productId())
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));

        int delta = command.quantityDelta();
        if (delta == 0) {
            return product;
        }
        if (delta > 0) {
            product.increaseStock(delta);
        } else {
            product.decreaseStock(Math.abs(delta));
        }

        return productRepository.save(product);
    }

    @Override
    public Product setActive(SetProductActiveCommand command) {
        requireOwnerOrAdmin();

        Product product = productRepository.findById(command.productId())
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado"));

        if (command.active()) product.activate();
        else product.deactivate();

        return productRepository.save(product);
    }

    private void requireOwnerOrAdmin() {
        var actor = currentUserProvider.currentUser();
        boolean ok = actor.hasRole("ROLE_OWNER") || actor.hasRole("ROLE_ADMIN");
        if (!ok) throw new SecurityException("No tienes permisos para administrar productos");
    }
}