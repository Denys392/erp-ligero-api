package com.denys.erp_ligero_api.customers.application.service;

import com.denys.erp_ligero_api.auth.domain.port.out.CurrentUserProvider;
import com.denys.erp_ligero_api.customers.application.command.CreateCustomerCommand;
import com.denys.erp_ligero_api.customers.application.command.UpdateCustomerCommand;
import com.denys.erp_ligero_api.customers.domain.model.Customer;
import com.denys.erp_ligero_api.customers.domain.port.in.CreateCustomerUseCase;
import com.denys.erp_ligero_api.customers.domain.port.in.DeactivateCustomerUseCase;
import com.denys.erp_ligero_api.customers.domain.port.in.GetCustomerUseCase;
import com.denys.erp_ligero_api.customers.domain.port.in.UpdateCustomerUseCase;
import com.denys.erp_ligero_api.customers.domain.port.out.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class CustomerApplicationService implements
        CreateCustomerUseCase,
        GetCustomerUseCase,
        DeactivateCustomerUseCase,
        UpdateCustomerUseCase {

    private final CustomerRepository repository;
    private final CurrentUserProvider currentUserProvider;

    public CustomerApplicationService(CustomerRepository repository, CurrentUserProvider currentUserProvider) {
        this.repository = repository;
        this.currentUserProvider = currentUserProvider;
    }

    @Override
    public Customer create(CreateCustomerCommand command) {
        requireAuthenticated();

        if (command.dni() != null && !command.dni().isBlank() && repository.existsByDni(command.dni())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese DNI");
        }

        Customer customer = new Customer(
                null,
                command.name(),
                command.dni(),
                command.address(),
                command.phone(),
                true
        );
        return repository.save(customer);
    }

    @Override
    public Customer getById(Long id) {
        requireAuthenticated();
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
    }

    @Override
    public Customer deactivate(Long customerId) {
        requireOwnerOrAdmin();

        Customer existing = repository.findById(customerId)
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));

        existing.deactivate();
        return repository.save(existing);
    }

    private void requireAuthenticated() {
        currentUserProvider.currentUser();
    }

    private void requireOwnerOrAdmin() {
        var actor = currentUserProvider.currentUser();
        if (!(actor.hasRole("ROLE_OWNER") || actor.hasRole("ROLE_ADMIN"))) {
            throw new SecurityException("No tienes permisos para desactivar clientes");
        }
    }

    @Override
    public Customer update(UpdateCustomerCommand command) {
        requireAuthenticated();

        Customer existing = repository.findById(command.id())
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));

        if (command.dni() != null && !command.dni().isBlank()) {
            var other = repository.findByDni(command.dni());
            if (other.isPresent() && !other.get().getId().equals(existing.getId())) {
                throw new IllegalArgumentException("Ya existe un cliente con ese DNI");
            }
        }

        if (command.name() != null) {
            existing.changeName(command.name());
        }
        if (command.dni() != null) {
            existing.changeDni(command.dni());
        }
        if (command.address() != null) {
            existing.assignAddress(command.address());
        }
        if (command.phone() != null) {
            existing.assignPhone(command.phone());
        }

        return repository.save(existing);
    }
}