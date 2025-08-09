package com.ceiba.biblioteca.books.domain.service;

import com.ceiba.biblioteca.users.infraestructure.dto.UserDTO;

public interface BookService {
    UserDTO getUserById(String id);
}
