package com.ceiba.biblioteca.prestamo.infraestructure.dto;

public class PrestamoRequest {

    private String isbn;

    private String identificacionUsuario;

    private int tipoUsuario;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getIdentificacionUsuario() {
        return identificacionUsuario;
    }

    public void setIdentificacionUsuario(String identificacionUsuario) {
        this.identificacionUsuario = identificacionUsuario;
    }

    /**
     * Obtiene el tipo de usuario como String, independientemente de si fue enviado como Integer o String
     * @return El tipo de usuario como String
     */
    public String getTipoUsuario() {
        return String.valueOf(tipoUsuario);
    }

    public void setTipoUsuario(int tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}
