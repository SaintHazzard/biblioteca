package com.ceiba.biblioteca.prestamo.domain.service;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;

public interface PrestamoDomainService {
    Prestamo crearPrestamo(Prestamo datos);
    Prestamo obtenerPrestamo(Long id);
}

