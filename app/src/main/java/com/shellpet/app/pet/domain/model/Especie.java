// domain/model/Especie.java
package com.shellpet.app.pet.domain.model;

import java.util.Set;

public record Especie(String valor) {
    private static final Set<String> ESPECIES_VALDAS = Set.of("PERRO", "GATO", "OTRO");

    public Especie {
        if (valor == null || valor.isBlank()) {
            valor = "PERRO";
        }
        String limpio = valor.trim().toUpperCase();
        if (!ESPECIES_VALDAS.contains(limpio)) {
            throw new IllegalArgumentException("Especie no soportada: " + valor);
        }
        valor = limpio;
    }

    public static Especie de(String valor) {
        return new Especie(valor);
    }
}