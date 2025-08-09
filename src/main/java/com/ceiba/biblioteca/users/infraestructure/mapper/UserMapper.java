package com.ceiba.biblioteca.users.infraestructure.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.ceiba.biblioteca.users.domain.model.User;
import com.ceiba.biblioteca.users.infraestructure.dto.UserDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDTO toDto(User user);
    List<UserDTO> toDtoList(List<User> users);
}
