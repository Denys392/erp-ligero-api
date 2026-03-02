package com.denys.erp_ligero_api.users.infrastructure.web.dto;

public record CreateUserRequest(
        String email,
        String password,
        String role,
        Boolean enabled
) {}