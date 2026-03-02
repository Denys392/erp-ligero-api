package com.denys.erp_ligero_api.products.domain.model;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String name;
    private final String code;
    private String description;
    private BigDecimal price;
    private int stock;
    private String category;
    private boolean active;

    public Product(Long id, String name, String code, String description, BigDecimal price, int stock, String category, boolean active) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        if (code == null || code.isBlank()){
            throw new IllegalArgumentException("Código obligatorio");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Precio inválido");
        }
        if (stock < 0){
            throw new IllegalArgumentException("Inserte un stock válido");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Categoria es obligatorio");
        }

        this.id = id;
        this.name = name;
        this.code = code;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.active = active;
    }

    public void increaseStock(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Cantidad inválida");
        }
        this.stock += quantity;
    }

    public void decreaseStock(int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("Cantidad inválida");
        }
        if (this.stock < quantity){
            throw new IllegalStateException("Stock insuficiente");
        }
        this.stock -= quantity;
    }

    public void changePrice(BigDecimal newPrice){
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(("Precio inválido"));
        }

        this.price = newPrice;
    }

    public void changeName(String newName){
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        this.name = newName;
    }

    public void changeDescription(String newDescription){
        if (newDescription == null || newDescription.isBlank()) {
            throw new IllegalArgumentException("Descipción obligatorio");
        }
        this.description = newDescription;
    }

    public void changeCategory(String newCategory){
        if (newCategory == null || newCategory.isBlank()) {
            throw new IllegalArgumentException("Categoría es obligatoria");
        }
        this.category = newCategory;
    }

    public void deactivate() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public boolean isActive() {
        return active;
    }
}
