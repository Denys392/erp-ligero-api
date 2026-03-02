package com.denys.erp_ligero_api.auth.infraestructure.security;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class SpringSecurityCurrentUserProvider implements CurrentUserProvider {

    @Override
    public AuthUser currentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new SecurityException("No autenticado");
        }

        var roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());

        if (authentication.getPrincipal() instanceof AuthPrincipal(Long id, String email)) {
            return new AuthUser(id, email, roles);
        }

        throw new SecurityException("Principal inválido");
    }
}