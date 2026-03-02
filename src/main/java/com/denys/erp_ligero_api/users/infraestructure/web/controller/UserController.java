package com.denys.erp_ligero_api.users.infraestructure.web.controller;

import com.denys.erp_ligero_api.users.application.command.CreateUserCommand;
import com.denys.erp_ligero_api.users.domain.model.Role;
import com.denys.erp_ligero_api.users.domain.port.in.CreateUserUseCase;
import com.denys.erp_ligero_api.users.domain.port.in.GetUserUseCase;
import com.denys.erp_ligero_api.users.infraestructure.web.dto.CreateUserRequest;
import com.denys.erp_ligero_api.users.infraestructure.web.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase, GetUserUseCase getUserUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
    }

    @PreAuthorize("hasAnyRole('ADMIN','OWNER')")
    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody CreateUserRequest request) {
        Role role = Role.valueOf(request.role());
        boolean enabled = request.enabled() == null || request.enabled();

        var user = createUserUseCase.create(new CreateUserCommand(
                request.email(),
                request.password(),
                role,
                enabled
        ));

        return ResponseEntity.ok(toResponse(user));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OWNER')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(getUserUseCase.getById(id)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public ResponseEntity<UserResponse> me() {
        return ResponseEntity.ok(toResponse(getUserUseCase.me()));
    }

    private UserResponse toResponse(com.denys.erp_ligero_api.users.domain.model.User user) {
        var roles = user.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
        return new UserResponse(user.getId(), user.getEmail(), roles, user.isEnabled());
    }
}