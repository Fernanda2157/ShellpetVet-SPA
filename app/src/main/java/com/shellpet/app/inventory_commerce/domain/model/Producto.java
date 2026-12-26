package com.shellpet.app.inventory_commerce.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Producto {
    private final Long id;
    private final Long categoriaId;
    private String codigoBarras;
    private String nombre;
    private String descripcion;
    private boolean esInsumoMedico;
    private int stockMinimo;
    private Double precioCompra;
    private Double precioVenta;
    private final List<Lote> lotes;

    public Producto(Long id, Long categoriaId, String codigoBarras, String nombre, String descripcion,
                    boolean esInsumoMedico, int stockMinimo, Double precioCompra, Double precioVenta, List<Lote> lotes) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (precioVenta == null || precioVenta < 0) {
            throw new IllegalArgumentException("El precio de venta debe ser un valor válido.");
        }
        this.id = id;
        this.categoriaId = categoriaId;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre.trim();
        this.descripcion = descripcion;
        this.esInsumoMedico = esInsumoMedico;
        this.stockMinimo = stockMinimo > 0 ? stockMinimo : 5;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.lotes = lotes != null ? new ArrayList<>(lotes) : new ArrayList<>();
    }

    public int getStockTotal() {
        return lotes.stream().mapToInt(Lote::getCantidadActual).sum();
    }

    public boolean requiereReabastecimiento() {
        return getStockTotal() <= stockMinimo;
    }

    // Descuenta stock aplicando estrategia FEFO (First Expired, First Out)
    public void descontarDosisVacuna(Long loteId, int cantidad) {
        Lote loteAfectado = lotes.stream()
                .filter(l -> l.getId().equals(loteId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Lote no encontrado para el producto: " + nombre));

        if (loteAfectado.estaCaducado()) {
            throw new IllegalStateException("No se puede aplicar una vacuna de un lote caducado: " + loteAfectado.getNumeroLote());
        }

        loteAfectado.descontarStock(cantidad);
    }

    // Getters Inmutables
    public Long getId() { return id; }
    public Long getCategoriaId() { return categoriaId; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public boolean isEsInsumoMedico() { return esInsumoMedico; }
    public int getStockMinimo() { return stockMinimo; }
    public Double getPrecioCompra() { return precioCompra; }
    public Double getPrecioVenta() { return precioVenta; }
    public List<Lote> getLotes() { return Collections.unmodifiableList(lotes); }
}