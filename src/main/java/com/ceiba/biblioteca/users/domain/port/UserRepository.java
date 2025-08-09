package com.ceiba.biblioteca.users.domain.port;

import java.util.Optional;

import com.ceiba.biblioteca.users.domain.model.User;

public interface UserRepository {
    Optional<User> findById(String id);
}
