package com.shellpet.app.inventory_commerce.application.dto;
public record ReporteVentasDTO(
    Long productoId,
    String nombreProducto,
    long cantidadVendida,
    Double totalRecaudado
) {}