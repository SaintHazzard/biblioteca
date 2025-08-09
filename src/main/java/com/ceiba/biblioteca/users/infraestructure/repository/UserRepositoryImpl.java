package com.ceiba.biblioteca.users.infraestructure.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ceiba.biblioteca.users.domain.model.User;
import com.ceiba.biblioteca.users.domain.port.UserRepository;


@Repository
public interface UserRepositoryImpl extends JpaRepository<User, String>,UserRepository  {


}
