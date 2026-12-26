// domain/model/SexoMascota.java
package com.shellpet.app.pet.domain.model;

import java.util.Set;

public record SexoMascota(String valor) {
    private static final Set<String> SEXOS_VALIDOS = Set.of("MACHO", "HEMBRA");

    public SexoMascota {
        if (valor == null || valor.isBlank()) {
            valor = "MACHO";
        }
        String limpio = valor.trim().toUpperCase();
        if (!SEXOS_VALIDOS.contains(limpio)) {
            throw new IllegalArgumentException("Sexo no válido para la mascota: " + valor);
        }
        valor = limpio;
    }

    public static SexoMascota de(String valor) {
        return new SexoMascota(valor);
    }
}