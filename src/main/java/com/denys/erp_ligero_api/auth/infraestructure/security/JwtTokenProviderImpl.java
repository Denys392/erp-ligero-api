package com.denys.erp_ligero_api.auth.infraestructure.security;

import com.denys.erp_ligero_api.auth.domain.port.out.JwtTokenProvider;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.*;

@Component
public class JwtTokenProviderImpl implements JwtTokenProvider {

    private final Key key;
    private final long expirationMillis;

    public JwtTokenProviderImpl(
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.expiration-ms:3600000}") long expirationMillis
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMillis = expirationMillis;
    }

    @Override
    public String generateToken(Long userId, String email, Set<String> roles) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMillis);

        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("email", email)
                .claim("roles", new ArrayList<>(roles))
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public boolean validate(String token) {
        try {
            parse(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public Long getUserId(String token) {
        return Long.valueOf(parse(token).getBody().getSubject());
    }

    @Override
    public String getEmail(String token) {
        return parse(token).getBody().get("email", String.class);
    }

    @SuppressWarnings("unchecked")
    @Override
    public Set<String> getRoles(String token) {
        List<String> roles = parse(token).getBody().get("roles", List.class);
        return roles == null ? Set.of() : new HashSet<>(roles);
    }

    private Jws<Claims> parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}