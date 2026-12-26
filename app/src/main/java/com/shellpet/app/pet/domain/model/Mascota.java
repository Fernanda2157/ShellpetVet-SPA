// domain/model/Mascota.java
package com.shellpet.app.pet.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Mascota {
    private final Long id;
    private final Long clienteId;
    private String nombre;
    private Especie especie;
    private Raza raza;
    private LocalDate fechaNacimiento;
    private SexoMascota sexo;
    private boolean esterilizado;
    private TipoManto tipoManto;
    private String observacionesMedicas;
    private final LocalDateTime creadoEn;

    // Constructor de Creación
    public Mascota(Long clienteId, String nombre, Especie especie, Raza raza,
                   LocalDate fechaNacimiento, SexoMascota sexo, boolean esterilizado,
                   TipoManto tipoManto, String observacionesMedicas) {
        if (clienteId == null) {
            throw new IllegalArgumentException("La mascota debe estar asociada obligatoriamente a un tutor (clienteId).");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mascota es obligatorio.");
        }
        this.id = null;
        this.clienteId = clienteId;
        this.nombre = nombre.trim();
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.esterilizado = esterilizado;
        this.tipoManto = tipoManto;
        this.observacionesMedicas = observacionesMedicas != null ? observacionesMedicas.trim() : "";
        this.creadoEn = LocalDateTime.now();
    }

    // Constructor Completo de Reconstrucción desde Persistencia
    public Mascota(Long id, Long clienteId, String nombre, Especie especie, Raza raza,
                   LocalDate fechaNacimiento, SexoMascota sexo, boolean esterilizado,
                   TipoManto tipoManto, String observacionesMedicas, LocalDateTime creadoEn) {
        this.id = id;
        this.clienteId = clienteId;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.esterilizado = esterilizado;
        this.tipoManto = tipoManto;
        this.observacionesMedicas = observacionesMedicas;
        this.creadoEn = creadoEn;
    }

    // Lógica de Dominio
    public void marcarComoEsterilizado() {
        this.esterilizado = true;
    }

    public void actualizarObservaciones(String nuevasObservaciones) {
        this.observacionesMedicas = nuevasObservaciones != null ? nuevasObservaciones.trim() : "";
    }

    // Getters Inmutables
    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public String getNombre() { return nombre; }
    public Especie getEspecie() { return especie; }
    public Raza getRaza() { return raza; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public SexoMascota getSexo() { return sexo; }
    public boolean isEsterilizado() { return esterilizado; }
    public TipoManto getTipoManto() { return tipoManto; }
    public String getObservacionesMedicas() { return observacionesMedicas; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}