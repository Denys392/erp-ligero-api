package com.denys.erp_ligero_api.auth.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.JwtTokenProvider;
import com.denys.erp_ligero_api.users.domain.model.User;
import com.denys.erp_ligero_api.users.domain.port.out.PasswordHasher;
import com.denys.erp_ligero_api.users.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class AuthApplicationService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthApplicationService(
            UserRepository userRepository,
            PasswordHasher passwordHasher,
            JwtTokenProvider jwtTokenProvider
    ) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new SecurityException("Credenciales inválidas"));

        if (!user.isEnabled()) {
            throw new SecurityException("Usuario deshabilitado");
        }

        if (!passwordHasher.matches(password, user.getPassword())) {
            throw new SecurityException("Credenciales inválidas");
        }

        var roles = user.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
        return jwtTokenProvider.generateToken(user.getId(), user.getEmail(), roles);
    }
}