package com.denys.erp_ligero_api.users.domain.port.out;

import com.denys.erp_ligero_api.users.domain.model.User;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface UserRepository {
    User save(User user);

    Optional<User> findByEmail(String email);

    Optional<User> findById(Long id);

    boolean existsByEmail(String email);
}
