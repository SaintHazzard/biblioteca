package com.ceiba.biblioteca.prestamo.application.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ceiba.biblioteca.prestamo.application.services.PrestamoAppService;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoExitosoDTO;
import com.ceiba.biblioteca.prestamo.infraestructure.dto.PrestamoRequest;


@RestController
@RequestMapping("prestamo")
public class PrestamoControlador {

    private final PrestamoAppService prestamoService;

    public PrestamoControlador(PrestamoAppService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping
    public PrestamoExitosoDTO crearPrestamo(@RequestBody PrestamoRequest prestamoRequest) {
        return prestamoService.crearPrestamo(prestamoRequest);
    }


    @GetMapping("/{id}")
    public PrestamoDTO getById(@PathVariable Long id) {
        return prestamoService.getById(id);
    }

    
}

