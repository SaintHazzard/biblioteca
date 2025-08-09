package com.ceiba.biblioteca.prestamo.infraestructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.port.PrestamoRepository;

@Repository
public interface PrestamoRepositoryImpl extends JpaRepository<Prestamo, Long>, PrestamoRepository {
    
}
