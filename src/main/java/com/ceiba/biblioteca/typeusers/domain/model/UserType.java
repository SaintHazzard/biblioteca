package com.ceiba.biblioteca.typeusers.domain.model;

/**
 * Enum que representa los tipos de usuario de la biblioteca
 */
public enum UserType {
    AFILIADO(1, "AFILIADO", 10),
    EMPLEADO(2, "EMPLEADO", 8),
    INVITADO(3, "INVITADO", 7);
    
    private final int id;
    private final String nombre;
    private final int diasPrestamo;
    
    UserType(int id, String nombre, int diasPrestamo) {
        this.id = id;
        this.nombre = nombre;
        this.diasPrestamo = diasPrestamo;
    }
    
    public int getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getDiasPrestamo() {
        return diasPrestamo;
    }
    
    /**
     * Obtiene un tipo de usuario por su ID
     * @param id ID del tipo de usuario
     * @return El tipo de usuario correspondiente o null si no existe
     */
    public static UserType getById(int id) {
        for (UserType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        return null;
    }
    
    /**
     * Obtiene un tipo de usuario por su ID en formato String
     * @param id ID del tipo de usuario como String
     * @return El tipo de usuario correspondiente o null si no existe
     */
    public static UserType getById(String id) {
        try {
            int numericId = Integer.parseInt(id);
            return getById(numericId);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
