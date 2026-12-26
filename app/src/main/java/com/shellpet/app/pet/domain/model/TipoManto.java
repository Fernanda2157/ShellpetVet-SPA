// domain/model/TipoManto.java
package com.shellpet.app.pet.domain.model;

public record TipoManto(String tipo) {
    public TipoManto {
        if (tipo == null || tipo.isBlank()) {
            tipo = "CORTO";
        } else {
            tipo = tipo.trim().toUpperCase();
        }
    }

    public static TipoManto de(String tipo) {
        return new TipoManto(tipo);
    }
}