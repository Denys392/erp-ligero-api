package com.denys.erp_ligero_api.auth.domain.port.out;

import java.util.Set;

public interface JwtTokenProvider {
    String generateToken(Long userId, String email, Set<String> roles);
    boolean validate(String token);
    Long getUserId(String token);
    String getEmail(String token);
    Set<String> getRoles(String token);
}