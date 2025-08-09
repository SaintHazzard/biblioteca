package com.ceiba.biblioteca.prestamo.domain.port;

import java.util.Optional;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;

public interface PrestamoRepository {
    
    Prestamo save(Prestamo prestamo);

    Optional<Prestamo> findById(Long id);

    boolean existsByIdentificacionUsuarioAndTipoUsuario(
      String identificacionUsuario, int tipoUsuario
    );
}
