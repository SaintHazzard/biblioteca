package com.ceiba.biblioteca.typeusers.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class TypeUser {

    @Id
    @Column(length = 10)
    private String id;

    private String tipoUsuario;

    private String nombre;

    private int diasPrestamo;

    public TypeUser() {
    }

    public TypeUser(String id, String tipoUsuario, String nombre, int diasPrestamo) {
        this.id = id;
        this.tipoUsuario = tipoUsuario;
        this.nombre = nombre;
        this.diasPrestamo = diasPrestamo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }
}
