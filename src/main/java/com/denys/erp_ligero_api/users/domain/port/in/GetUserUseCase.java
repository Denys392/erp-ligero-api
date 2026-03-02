package com.denys.erp_ligero_api.users.domain.port.in;

import com.denys.erp_ligero_api.users.domain.model.User;

public interface GetUserUseCase {
    User getById(Long id);
    User me();
}
