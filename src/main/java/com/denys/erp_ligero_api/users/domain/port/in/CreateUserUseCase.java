package com.denys.erp_ligero_api.users.domain.port.in;

import com.denys.erp_ligero_api.users.application.command.CreateUserCommand;
import com.denys.erp_ligero_api.users.domain.model.User;

public interface CreateUserUseCase {
    User create(CreateUserCommand command);
}
