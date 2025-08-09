package com.ceiba.biblioteca.typeusers.infraestructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ceiba.biblioteca.typeusers.domain.model.TypeUser;

@Repository
public interface TypeUserJpaRepository extends JpaRepository<TypeUser, String> {
    // JpaRepository ya proporciona los métodos básicos como findById, save, deleteAll, etc.
}
