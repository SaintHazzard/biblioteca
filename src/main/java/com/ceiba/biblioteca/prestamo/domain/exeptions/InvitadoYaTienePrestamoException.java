package com.ceiba.biblioteca.prestamo.domain.exeptions;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvitadoYaTienePrestamoException extends RuntimeException {
    public InvitadoYaTienePrestamoException(String idUsuario) {
        super(String.format(
            "El usuario con identificación %s ya tiene un libro prestado por lo cual no se le puede realizar otro préstamo",
            idUsuario
        ));
    }
}

