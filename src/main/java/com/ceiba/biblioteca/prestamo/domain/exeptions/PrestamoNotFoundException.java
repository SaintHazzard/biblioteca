package com.ceiba.biblioteca.prestamo.domain.exeptions;

/**
 * Exception thrown when a requested Prestamo is not found
 */
public class PrestamoNotFoundException extends RuntimeException {
    
    public PrestamoNotFoundException(String message) {
        super(message);
    }
    
    public PrestamoNotFoundException(Long id) {
        super("Préstamo no existe con id: " + id);
    }
}
