package com.shellpet.app.preventive_medicine.domain.model;

public record TipoVacuna(String nombre) {
    public TipoVacuna {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El tipo o nombre de la vacuna es obligatorio.");
        }
        nombre = nombre.trim().toUpperCase();
    }

    public static TipoVacuna de(String nombre) {
        return new TipoVacuna(nombre);
    }
}