package com.ceiba.biblioteca.prestamo.application.services;

import org.springframework.stereotype.Service;

import com.ceiba.biblioteca.prestamo.domain.model.Prestamo;
import com.ceiba.biblioteca.prestamo.domain.service.PrestamoDomainService;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoExitosoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoRequest;
import com.ceiba.biblioteca.prestamo.infraestructure.mappers.PrestamoMapper;


@Service
public class PrestamoAppService {

    private final PrestamoDomainService domain;
    private final PrestamoMapper mapper;

    public PrestamoAppService(PrestamoDomainService domain, PrestamoMapper mapper) {
        this.domain = domain;
        this.mapper = mapper;
    }

    public PrestamoExitosoDTO crearPrestamo(PrestamoRequest req) {
        Prestamo p = domain.crearPrestamo(mapper.toPrestamo(req));
        return mapper.toPrestamoExitosoDTO(p);
    }

    public PrestamoDTO getById(Long id) {
        Prestamo p = domain.obtenerPrestamo(id);
        return mapper.toDto(p);
    }
}
