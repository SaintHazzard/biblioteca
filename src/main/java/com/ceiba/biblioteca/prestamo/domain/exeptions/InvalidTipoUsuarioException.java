package com.ceiba.biblioteca.prestamo.domain.exeptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidTipoUsuarioException extends RuntimeException {
    public InvalidTipoUsuarioException(String msg) {
        super(msg);
    }
}

