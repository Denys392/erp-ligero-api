package com.denys.erp_ligero_api.customers.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers", indexes = {
        @Index(name = "idx_customers_dni", columnList = "dni", unique = true)
})
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String dni;

    private String address;
    private String phone;

    private boolean active;

    public CustomerEntity() {}

    public CustomerEntity(Long id, String name, String dni, String address, String phone, boolean active) {
        this.id = id;
        this.name = name;
        this.dni = dni;
        this.address = address;
        this.phone = phone;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDni() { return dni; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public boolean isActive() { return active; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDni(String dni) { this.dni = dni; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setActive(boolean active) { this.active = active; }
}