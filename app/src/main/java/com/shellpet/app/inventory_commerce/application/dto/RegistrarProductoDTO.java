package com.shellpet.app.inventory_commerce.application.dto;


public record RegistrarProductoDTO(
    Long categoriaId,
    String codigoBarras,
    String nombre,
    String descripcion,
    boolean esInsumoMedico,
    int stockMinimo,
    double precioCompra,
    double precioVenta,
    // Campos opcionales para el lote inicial (si es insumo médico)
    String numeroLote,
    java.time.LocalDate fechaCaducidad,
    Integer cantidadInicial
) {}