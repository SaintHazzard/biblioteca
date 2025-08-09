package com.ceiba.biblioteca.users.application.services;

import org.springframework.stereotype.Service;

import com.ceiba.biblioteca.users.domain.port.UserRepository;
import com.ceiba.biblioteca.users.domain.service.UserService;
import com.ceiba.biblioteca.users.infraestructure.dto.UserDTO;
import com.ceiba.biblioteca.users.infraestructure.mapper.UserMapper;




@Service
public class UsersServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    
    public UsersServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDTO getUserById(String id) {
        return userMapper.toDto(userRepository.findById(id).get());
    }
}
