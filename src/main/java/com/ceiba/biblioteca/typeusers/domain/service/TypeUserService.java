package com.ceiba.biblioteca.typeusers.domain.service;

import com.ceiba.biblioteca.typeusers.infraestructure.dto.TypeUserDTO;

public interface TypeUserService {
    TypeUserDTO getUserById(String id);
}
