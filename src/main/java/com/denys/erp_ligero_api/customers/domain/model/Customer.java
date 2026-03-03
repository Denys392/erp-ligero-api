package com.denys.erp_ligero_api.customers.domain.model;

public class Customer {

    private final Long id;
    private String name;
    private String dni;
    private String address;
    private String phone;
    private boolean active;

    public Customer(Long id, String name, String dni, String address, String phone, boolean active) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (dni != null && dni.length() != 8) {
            throw new IllegalArgumentException("DNI inválido");
        }
        this.id = id;
        this.name = name;
        this.dni = dni;
        this.address = address;
        this.phone = phone;
        this.active = active;
    }

    public Customer(Long id, String name, String dni) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (dni != null && dni.length() != 8) {
            throw new IllegalArgumentException("DNI inválido");
        }

        this.id = id;
        this.name = name;
        this.dni = dni;
        this.active = true;
    }

    public void changeName(String name) {
        if (!active) throw new IllegalStateException("No se puede modificar un cliente inactivo");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio");
        this.name = name;
    }

    public void changeDni(String dni) {
        if (!active) throw new IllegalStateException("No se puede modificar un cliente inactivo");
        if (dni != null && !dni.isBlank() && dni.length() != 8) throw new IllegalArgumentException("DNI inválido");
        this.dni = (dni != null && dni.isBlank()) ? null : dni;
    }

    public void assignAddress(String address) {
        if (!active) throw new IllegalStateException("No se puede modificar un cliente inactivo");
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        }
        this.address = address;
    }

    public void assignPhone(String phone) {
        if (!active) {
            throw new IllegalStateException("No se puede modificar un cliente inactivo");
        }
        if (phone == null || !phone.matches("\\d{9}")) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        this.phone = phone;
    }

    public void deactivate() { this.active = false; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDni() { return dni; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public boolean isActive() { return active; }
}