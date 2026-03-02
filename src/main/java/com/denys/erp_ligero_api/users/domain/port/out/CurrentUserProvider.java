package com.denys.erp_ligero_api.users.domain.port.out;

import java.util.Set;

public interface CurrentUserProvider {
    AuthUser currentUser();

    record AuthUser(Long id, String email, Set<String> roles) {
        public boolean hasRole(String role) {
            return roles != null && roles.contains(role);
        }
    }
}