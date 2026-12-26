// domain/model/Temperamento.java
package com.shellpet.app.grooming.domain.model;

import java.util.Set;

public record Temperamento(String valor) {

    private static final Set<String> VALORES_PERMITIDOS = Set.of(
        "TRANQUILO", "NERVIOSO", "AGRESIVO", "ASUSTADIZO", "JUGUETON"
    );

    public Temperamento {
        if (valor == null || valor.isBlank()) {
            valor = "TRANQUILO";
        }
        
        String valorLimpio = valor.trim().toUpperCase();
        
        if (!VALORES_PERMITIDOS.contains(valorLimpio)) {
            throw new IllegalArgumentException("Temperamento no válido para el checklist: " + valor);
        }
        
        valor = valorLimpio;
    }

    public static Temperamento de(String valor) {
        return new Temperamento(valor);
    }
}