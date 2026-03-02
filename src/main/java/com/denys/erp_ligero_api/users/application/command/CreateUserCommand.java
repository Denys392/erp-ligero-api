package com.denys.erp_ligero_api.users.application.command;

import com.denys.erp_ligero_api.users.domain.model.Role;

public record CreateUserCommand(
        String email,
        String password,
        Role roleToCreate,
        boolean enabled
) {}
