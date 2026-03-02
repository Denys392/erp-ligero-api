package com.denys.erp_ligero_api.auth.infraestructure.web.controller;

import com.denys.erp_ligero_api.auth.application.service.AuthApplicationService;
import com.denys.erp_ligero_api.auth.infraestructure.web.dto.LoginRequest;
import com.denys.erp_ligero_api.auth.infraestructure.web.dto.LoginResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthApplicationService authService;

    public AuthController(AuthApplicationService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        String token = authService.login(request.email(), request.password());
        return ResponseEntity.ok(new LoginResponse(token, "Bearer"));
    }
}