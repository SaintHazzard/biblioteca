package com.ceiba.biblioteca.users.domain.service;

import com.ceiba.biblioteca.users.infraestructure.dto.UserDTO;

public interface UserService {

    UserDTO getUserById(String id);
}
