package com.shellpet.app.inventory_commerce.application.dto;

public record ProductoRespuestaDTO(
    Long id,
    Long categoriaId,
    String codigoBarras,
    String nombre,
    String descripcion,
    boolean esInsumoMedico,
    int stockMinimo,
    int stockTotal,
    Double precioCompra,
    Double precioVenta,
    boolean alertaStockBajo
) {}