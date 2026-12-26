package com.shellpet.app.inventory_commerce.domain.model;

import java.time.LocalDateTime;

public record MovimientoInventario(
    Long id,
    Long productoId,
    Long loteId,
    TipoMovimiento tipoMovimiento,
    int cantidad,
    Double precioUnitario,
    LocalDateTime fecha
) {
    public MovimientoInventario {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad del movimiento debe ser mayor a cero.");
        }
    }
}
