package com.denys.erp_ligero_api.auth.infraestructure.security;

import com.denys.erp_ligero_api.users.domain.model.Role;
import com.denys.erp_ligero_api.users.domain.model.User;
import com.denys.erp_ligero_api.users.domain.port.out.PasswordHasher;
import com.denys.erp_ligero_api.users.domain.port.out.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@Profile("dev")
public class DevAdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    private final String adminEmail;
    private final String adminPassword;
    private final boolean enabled;

    public DevAdminSeeder(
            UserRepository userRepository,
            PasswordHasher passwordHasher,
            @Value("${app.bootstrap.admin.email}") String adminEmail,
            @Value("${app.bootstrap.admin.password}") String adminPassword,
            @Value("${app.bootstrap.admin.enabled:true}") boolean enabled
    ) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
        this.enabled = enabled;
    }

    @Override
    public void run(String... args) {
        if (userRepository.existsByEmail(adminEmail)) {
            return;
        }

        String hashed = passwordHasher.hash(adminPassword);

        User admin = new User(
                null,
                adminEmail,
                hashed,
                Set.of(Role.ROLE_ADMIN),
                enabled
        );

        userRepository.save(admin);

        System.out.println("[DEV] Admin bootstrap creado: " + adminEmail);
    }
}