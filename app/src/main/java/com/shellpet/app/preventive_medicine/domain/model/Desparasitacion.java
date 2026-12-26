package com.shellpet.app.preventive_medicine.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Desparasitacion {
    private final Long id;
    private final Long mascotaId;
    private final String tipo; // "INTERNA" o "EXTERNA"
    private final String producto; // Nombre del desparasitante
    private final Double pesoAnimal;
    private final DosisAplicada dosis;
    private final LocalDateTime fechaAplicacion;
    private final LocalDate fechaProximaDosis;
    private final String veterinarioFirmante;
    private final String observaciones;

    public Desparasitacion(Long mascotaId, String tipo, String producto, Double pesoAnimal, 
                           DosisAplicada dosis, LocalDate fechaProximaDosis, 
                           String veterinarioFirmante, String observaciones) {
        if (mascotaId == null) throw new IllegalArgumentException("El ID de la mascota es obligatorio.");
        if (producto == null || producto.isBlank()) throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        
        this.id = null;
        this.mascotaId = mascotaId;
        this.tipo = tipo != null ? tipo.trim().toUpperCase() : "INTERNA";
        this.producto = producto.trim().toUpperCase();
        this.pesoAnimal = pesoAnimal;
        this.dosis = dosis != null ? dosis : new DosisAplicada(null, null, null);
        this.fechaAplicacion = LocalDateTime.now();
        this.fechaProximaDosis = fechaProximaDosis;
        this.veterinarioFirmante = veterinarioFirmante != null ? veterinarioFirmante.trim() : "Veterinario ShellPet";
        this.observaciones = observaciones != null ? observaciones.trim() : "";
    }

    // Constructor completo para persistencia
    public Desparasitacion(Long id, Long mascotaId, String tipo, String producto, Double pesoAnimal, 
                           DosisAplicada dosis, LocalDateTime fechaAplicacion, LocalDate fechaProximaDosis, 
                           String veterinarioFirmante, String observaciones) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.tipo = tipo;
        this.producto = producto;
        this.pesoAnimal = pesoAnimal;
        this.dosis = dosis;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaProximaDosis = fechaProximaDosis;
        this.veterinarioFirmante = veterinarioFirmante;
        this.observaciones = observaciones;
    }

    // Getters
    public Long getId() { return id; }
    public Long getMascotaId() { return mascotaId; }
    public String getTipo() { return tipo; }
    public String getProducto() { return producto; }
    public Double getPesoAnimal() { return pesoAnimal; }
    public DosisAplicada getDosis() { return dosis; }
    public LocalDateTime getFechaAplicacion() { return fechaAplicacion; }
    public LocalDate getFechaProximaDosis() { return fechaProximaDosis; }
    public String getVeterinarioFirmante() { return veterinarioFirmante; }
    public String getObservaciones() { return observaciones; }
}