// domain/model/Raza.java
package com.shellpet.app.pet.domain.model;

public record Raza(String nombre) {
    public Raza {
        if (nombre == null || nombre.isBlank()) {
            nombre = "MESTIZO";
        } else {
            nombre = nombre.trim().toUpperCase();
        }
    }

    public static Raza de(String nombre) {
        return new Raza(nombre);
    }
}
