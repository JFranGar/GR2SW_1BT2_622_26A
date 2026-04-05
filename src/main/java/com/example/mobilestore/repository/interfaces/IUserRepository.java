package com.example.mobilestore.repository.interfaces;

import com.example.mobilestore.model.User;
import java.util.Optional;

public interface IUserRepository {
    void save(User user);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}