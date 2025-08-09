package com.ceiba.biblioteca.utilities;

public enum ListaTiposUsuarios {
    USUARIOAFILIADO("usuario afiliado"),
    USUARIOEMPLEADO("usuario empleado de la biblioteca"),
    USUARIOINVITADO("usuario invitado");

    private final String nombre;

    ListaTiposUsuarios(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
