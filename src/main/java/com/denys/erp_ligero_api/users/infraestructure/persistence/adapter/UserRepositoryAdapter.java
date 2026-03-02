package com.denys.erp_ligero_api.users.infraestructure.persistence.adapter;

import com.denys.erp_ligero_api.users.domain.model.User;
import com.denys.erp_ligero_api.users.domain.port.out.UserRepository;
import com.denys.erp_ligero_api.users.infraestructure.persistence.entity.UserEntity;
import com.denys.erp_ligero_api.users.infraestructure.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements UserRepository {
    private final UserJpaRepository repository;

    public UserRepositoryAdapter(UserJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = toEntity(user);
        return toDomain(repository.save(entity));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(this::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    private UserEntity toEntity(User user) {
        return new UserEntity(
                    user.getId(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getRoles(),
                    user.isEnabled()
        );
    }

    private User toDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getRoles(),
                entity.isEnabled()
        );
    }
}
