package com.shellpet.app.inventory_commerce.domain.model;

import java.time.LocalDate;

public class Lote {
    private final Long id;
    private final String numeroLote;
    private final LocalDate fechaCaducidad;
    private final int cantidadInicial;
    private int cantidadActual;

    public Lote(Long id, String numeroLote, LocalDate fechaCaducidad, int cantidadInicial, int cantidadActual) {
        if (numeroLote == null || numeroLote.isBlank()) {
            throw new IllegalArgumentException("El número de lote es obligatorio.");
        }
        if (cantidadActual < 0) {
            throw new IllegalArgumentException("La cantidad actual del lote no puede ser negativa.");
        }
        this.id = id;
        this.numeroLote = numeroLote.trim().toUpperCase();
        this.fechaCaducidad = fechaCaducidad;
        this.cantidadInicial = cantidadInicial;
        this.cantidadActual = cantidadActual;
    }

    public void descontarStock(int cantidad) {
        if (cantidad > this.cantidadActual) {
            throw new IllegalStateException("Stock insuficiente en el lote " + numeroLote + ". Disponible: " + cantidadActual);
        }
        this.cantidadActual -= cantidad;
    }

    public boolean estaCaducado() {
        return fechaCaducidad != null && fechaCaducidad.isBefore(LocalDate.now());
    }

    // Getters
    public Long getId() { return id; }
    public String getNumeroLote() { return numeroLote; }
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public int getCantidadInicial() { return cantidadInicial; }
    public int getCantidadActual() { return cantidadActual; }
}