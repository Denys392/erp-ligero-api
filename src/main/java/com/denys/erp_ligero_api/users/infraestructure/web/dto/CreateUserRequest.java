package com.denys.erp_ligero_api.users.infraestructure.web.dto;

public record CreateUserRequest(
        String email,
        String password,
        String role,
        Boolean enabled
) {}