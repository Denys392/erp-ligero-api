package com.denys.erp_ligero_api.users.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import com.denys.erp_ligero_api.users.application.command.CreateUserCommand;
import com.denys.erp_ligero_api.users.domain.model.Role;
import com.denys.erp_ligero_api.users.domain.model.User;
import com.denys.erp_ligero_api.users.domain.port.in.CreateUserUseCase;
import com.denys.erp_ligero_api.users.domain.port.in.GetUserUseCase;
import com.denys.erp_ligero_api.users.domain.port.out.PasswordHasher;
import com.denys.erp_ligero_api.users.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;
import java.util.Set;

@Service
public class UserApplicationService implements CreateUserUseCase, GetUserUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final CurrentUserProvider currentUserProvider;

    public UserApplicationService(
            UserRepository userRepository,
            PasswordHasher passwordHasher,
            CurrentUserProvider currentUserProvider
    ) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.currentUserProvider = currentUserProvider;
    }

    @Transactional
    @Override
    public User create(CreateUserCommand command) {
        authorizeRoleCreation(command.roleToCreate());

        if (userRepository.existsByEmail(command.email())) {
            throw new IllegalArgumentException("Ya existe un usuario con ese email");
        }

        String hashed = passwordHasher.hash(command.password());

        User user = new User(
                null,
                command.email(),
                hashed,
                Set.of(command.roleToCreate()),
                command.enabled()
        );

        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
    }

    @Override
    @Transactional(readOnly = true)
    public User me() {
        var authUser = currentUserProvider.currentUser();
        return userRepository.findById(authUser.id())
                .orElseThrow(() -> new NoSuchElementException("Usuario no encontrado"));
    }

    private void authorizeRoleCreation(Role roleToCreate) {
        var actor = currentUserProvider.currentUser();

        boolean isAdmin = actor.hasRole("ROLE_ADMIN");
        boolean isOwner = actor.hasRole("ROLE_OWNER");

        if (!(isAdmin || isOwner)) {
            throw new SecurityException("No tienes permisos para crear usuarios");
        }

        if (roleToCreate == Role.ROLE_OWNER && !isAdmin) {
            throw new SecurityException("Solo un ADMIN puede crear OWNERS");
        }

        if (roleToCreate == Role.ROLE_ADMIN) {
            throw new SecurityException("No se permite crear ADMINs vía API");
        }

        if (roleToCreate == Role.ROLE_EMPLOYED && !(isAdmin || isOwner)) {
            throw new SecurityException("No tienes permisos para crear EMPLOYED");
        }
    }
}
