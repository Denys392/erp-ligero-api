package com.denys.erp_ligero_api.users.domain.model;

import java.util.Objects;
import java.util.Set;

public class User {
    private final Long id;
    private final String email;
    private final String password;
    private final Set<Role> roles;
    private final boolean enabled;

    public User(Long id, String email, String password, Set<Role> roles, boolean enabled) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        }

        if (roles == null || roles.isEmpty()) {
            throw new IllegalArgumentException("El usuario debe tener al menos un rol");
        }

        if (roles.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("Roles inválidos");
        }

        this.id = id;
        this.email = email;
        this.password = password;
        this.roles = Set.copyOf(roles);
        this.enabled = enabled;
    }

    public boolean isAdmin() { return roles.contains(Role.ROLE_ADMIN); }
    public boolean isOwner() { return roles.contains(Role.ROLE_OWNER); }
    public boolean isEmployee() { return roles.contains(Role.ROLE_EMPLOYED); }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Set<Role> getRoles() { return roles; }
    public boolean isEnabled() { return enabled; }
}