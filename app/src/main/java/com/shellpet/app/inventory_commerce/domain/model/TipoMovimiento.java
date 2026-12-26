package com.shellpet.app.inventory_commerce.domain.model;

import java.util.Set;

public record TipoMovimiento(String valor) {
    private static final Set<String> TIPOS_VALIDOS = Set.of(
        "ENTRADA_COMPRA", "SALIDA_VENTA", "USO_CLINICO_VACUNA", "PERDIDA"
    );

    public TipoMovimiento {
        if (valor == null || valor.isBlank()) {
            valor = "SALIDA_VENTA";
        }
        String limpio = valor.trim().toUpperCase();
        if (!TIPOS_VALIDOS.contains(limpio)) {
            throw new IllegalArgumentException("Tipo de movimiento de inventario no válido: " + valor);
        }
        valor = limpio;
    }

    public static TipoMovimiento de(String valor) {
        return new TipoMovimiento(valor);
    }
}
