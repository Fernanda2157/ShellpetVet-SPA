package com.shellpet.app.preventive_medicine.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RegistroVacuna {
    private final Long id;
    private final Long mascotaId;
    private final TipoVacuna vacuna;
    private final DosisAplicada dosis;
    private final LocalDateTime fechaAplicacion;
    private LocalDate fechaProximoRefuerzo;
    private String veterinarioFirmante;
    private String observaciones;

    // Constructor de Aplicación de Vacuna Nueva
    public RegistroVacuna(Long mascotaId, TipoVacuna vacuna, DosisAplicada dosis,
                          LocalDate fechaProximoRefuerzo, String veterinarioFirmante, String observaciones) {
        if (mascotaId == null) {
            throw new IllegalArgumentException("El ID de la mascota es obligatorio para registrar la vacuna.");
        }
        if (fechaProximoRefuerzo != null && fechaProximoRefuerzo.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de próximo refuerzo no puede ser en el pasado.");
        }
        this.id = null;
        this.mascotaId = mascotaId;
        this.vacuna = vacuna;
        this.dosis = dosis;
        this.fechaAplicacion = LocalDateTime.now();
        this.fechaProximoRefuerzo = fechaProximoRefuerzo;
        this.veterinarioFirmante = veterinarioFirmante != null ? veterinarioFirmante.trim() : "Veterinario ShellPet";
        this.observaciones = observaciones != null ? observaciones.trim() : "";
    }

    // Constructor Completo para Reconstrucción desde Persistencia
    public RegistroVacuna(Long id, Long mascotaId, TipoVacuna vacuna, DosisAplicada dosis,
                          LocalDateTime fechaAplicacion, LocalDate fechaProximoRefuerzo,
                          String veterinarioFirmante, String observaciones) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.vacuna = vacuna;
        this.dosis = dosis;
        this.fechaAplicacion = fechaAplicacion;
        this.fechaProximoRefuerzo = fechaProximoRefuerzo;
        this.veterinarioFirmante = veterinarioFirmante;
        this.observaciones = observaciones;
    }

    // Getters Inmutables
    public Long getId() { return id; }
    public Long getMascotaId() { return mascotaId; }
    public TipoVacuna getVacuna() { return vacuna; }
    public DosisAplicada getDosis() { return dosis; }
    public LocalDateTime getFechaAplicacion() { return fechaAplicacion; }
    public LocalDate getFechaProximoRefuerzo() { return fechaProximoRefuerzo; }
    public String getVeterinarioFirmante() { return veterinarioFirmante; }
    public String getObservaciones() { return observaciones; }
}