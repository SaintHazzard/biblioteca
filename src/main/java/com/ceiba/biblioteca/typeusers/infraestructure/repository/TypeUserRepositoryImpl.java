package com.ceiba.biblioteca.typeusers.infraestructure.repository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ceiba.biblioteca.typeusers.domain.model.TypeUser;
import com.ceiba.biblioteca.typeusers.domain.port.TypeUserRepository;

@Repository
public class TypeUserRepositoryImpl implements TypeUserRepository {
    
    @Autowired
    private TypeUserJpaRepository typeUserJpaRepository;
    
    @Override
    public Optional<TypeUser> findById(String id) {
        return typeUserJpaRepository.findById(id);
    }
    
    @Override
    public TypeUser save(TypeUser typeUser) {
        return typeUserJpaRepository.save(typeUser);
    }
    
    @Override
    public void deleteAll() {
        typeUserJpaRepository.deleteAll();
    }
}
