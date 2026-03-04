package com.denys.erp_ligero_api.sales.infrastructure.persistence.adapter;

import com.denys.erp_ligero_api.sales.domain.model.Sale;
import com.denys.erp_ligero_api.sales.domain.model.SaleItem;
import com.denys.erp_ligero_api.sales.domain.port.out.SaleRepository;
import com.denys.erp_ligero_api.sales.infrastructure.persistence.entity.SaleEntity;
import com.denys.erp_ligero_api.sales.infrastructure.persistence.entity.SaleItemEntity;
import com.denys.erp_ligero_api.sales.infrastructure.persistence.repository.SaleJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class SaleRepositoryAdapter implements SaleRepository {

    private final SaleJpaRepository repository;

    public SaleRepositoryAdapter(SaleJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Sale save(Sale sale) {
        SaleEntity saved = repository.save(toEntity(sale));
        return toDomain(saved);
    }

    @Override
    public Optional<Sale> findById(Long id) {
        return repository.findWithItemsById(id).map(this::toDomain);
    }

    public Optional<Sale> findByReceiptNumber(String receiptNumber) {
        return repository.findWithItemsByReceiptNumber(receiptNumber).map(this::toDomain);
    }

    private SaleEntity toEntity(Sale sale) {
        SaleEntity e = new SaleEntity();
        e.setId(sale.getId());
        e.setReceiptNumber(sale.getReceiptNumber());
        e.setCustomerId(sale.getCustomerId());
        e.setCustomerName(sale.getCustomerName());
        e.setSellerUserId(sale.getSellerUserId());
        e.setCreatedAt(sale.getCreatedAt());
        e.setTotal(sale.getTotal());

        var items = sale.getItems().stream().map(it -> {
            SaleItemEntity ie = new SaleItemEntity();
            ie.setSale(e);
            ie.setProductId(it.getProductId());
            ie.setProductCode(it.getProductCode());
            ie.setProductName(it.getProductName());
            ie.setUnitPrice(it.getUnitPrice());
            ie.setQuantity(it.getQuantity());
            ie.setLineTotal(it.getLineTotal());
            return ie;
        }).toList();

        e.getItems().clear();
        e.getItems().addAll(items);
        return e;
    }

    private Sale toDomain(SaleEntity e) {
        var items = e.getItems().stream()
                .map(it -> new SaleItem(
                        it.getProductId(),
                        it.getProductCode(),
                        it.getProductName(),
                        it.getUnitPrice(),
                        it.getQuantity()
                ))
                .toList();

        return new Sale(
                e.getId(),
                e.getReceiptNumber(),
                e.getCustomerId(),
                e.getCustomerName(),
                e.getSellerUserId(),
                e.getCreatedAt(),
                items
        );
    }
}