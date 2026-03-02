package com.denys.erp_ligero_api.users.infrastructure.web.dto;

import java.util.Set;

public record UserResponse(
        Long id,
        String email,
        Set<String> roles,
        boolean enabled
) {}