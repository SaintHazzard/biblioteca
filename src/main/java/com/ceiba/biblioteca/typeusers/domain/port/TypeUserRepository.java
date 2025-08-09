package com.ceiba.biblioteca.typeusers.domain.port;


import java.util.Optional;

import com.ceiba.biblioteca.typeusers.domain.model.TypeUser;

public interface TypeUserRepository {
    Optional<TypeUser> findById(String id);

    TypeUser save(TypeUser typeUser);

    void deleteAll();
}
