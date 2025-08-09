package com.ceiba.biblioteca.prestamo.domain.exeptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidTipoUsuarioException.class)
    public ResponseEntity<Map<String, String>> handleInvalidTipoUsuarioException(InvalidTipoUsuarioException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(InvitadoYaTienePrestamoException.class)
    public ResponseEntity<Map<String, String>> handleInvitadoYaTienePrestamoException(InvitadoYaTienePrestamoException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @ExceptionHandler(PrestamoNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlePrestamoNotFoundException(PrestamoNotFoundException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
