// domain/model/FichaGrooming.java
package com.shellpet.app.grooming.domain.model;

import com.shellpet.app.grooming.domain.model.estados.EstadoEnEspera;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class FichaGrooming {
    private final Long id;
    private final Long mascotaId;
    private final LocalDateTime fechaIngreso;
    private final List<String> servicios;
    private final ChecklistSalud checklist;
    private String indicacionesCliente;
    private String accesoriosIngreso;
    private String groomerAsignado;
    private Double precio;
    private EstadoServicioGrooming estado;

    // Constructor de creación con fecha personalizada (o actual si viene nula)
    public FichaGrooming(Long mascotaId, LocalDateTime fechaIngreso, List<String> servicios, ChecklistSalud checklist, Double precio) {
        if (servicios == null || servicios.isEmpty()) {
            throw new IllegalArgumentException("La ficha de grooming requiere al menos un servicio solicitado.");
        }
        if (precio == null || precio < 0) {
            throw new IllegalArgumentException("El precio del servicio de grooming debe ser mayor o igual a cero.");
        }
        this.id = null;
        this.mascotaId = mascotaId;
        this.fechaIngreso = fechaIngreso != null ? fechaIngreso : LocalDateTime.now();
        this.servicios = servicios;
        this.checklist = checklist;
        this.precio = precio;
        this.estado = new EstadoEnEspera();
    }

    // Mantén tu constructor antiguo por compatibilidad (si lo usas en otra parte)
    public FichaGrooming(Long mascotaId, List<String> servicios, ChecklistSalud checklist, Double precio) {
        this(mascotaId, LocalDateTime.now(), servicios, checklist, precio);
    }

    // Constructor completo para reconstrucción desde persistencia
    public FichaGrooming(Long id, Long mascotaId, LocalDateTime fechaIngreso, List<String> servicios,
                         ChecklistSalud checklist, String indicacionesCliente, String accesoriosIngreso,
                         String groomerAsignado, Double precio, EstadoServicioGrooming estado) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.fechaIngreso = fechaIngreso != null ? fechaIngreso : LocalDateTime.now();
        this.servicios = servicios;
        this.checklist = checklist;
        this.indicacionesCliente = indicacionesCliente;
        this.accesoriosIngreso = accesoriosIngreso;
        this.groomerAsignado = groomerAsignado;
        this.precio = precio;
        this.estado = estado;
    }
public void registrarDetallesIngreso(String indicaciones, String accesorios) {
        this.indicacionesCliente = indicaciones;
        this.accesoriosIngreso = accesorios;
    }
    // ... (resto de tus métodos de negocio y getters se quedan igual)
    public Long getId() { return id; }
    public Long getMascotaId() { return mascotaId; }
    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public List<String> getServicios() { return Collections.unmodifiableList(servicios); }
    public ChecklistSalud getChecklist() { return checklist; }
    public String getIndicacionesCliente() { return indicacionesCliente; }
    public String getAccesoriosIngreso() { return accesoriosIngreso; }
    public String getGroomerAsignado() { return groomerAsignado; }
    public Double getPrecio() { return precio; }
    public EstadoServicioGrooming getEstado() { return estado; }
public void asignarGroomer(String groomerAsignado) {
    this.groomerAsignado = groomerAsignado;
}
public void iniciarAtencion() {
        if (this.estado == null) {
            this.estado = new com.shellpet.app.grooming.domain.model.estados.EstadoEnEspera();
        }
        this.estado = this.estado.iniciarAtencion();
    }

    public void finalizarAtencion() {
        if (this.estado == null) {
            throw new IllegalStateException("El estado actual de la ficha no está definido.");
        }
        this.estado = this.estado.finalizarAtencion();
    }

    public void entregarAMascota() {
        if (this.estado == null) {
            throw new IllegalStateException("El estado actual de la ficha no está definido.");
        }
        this.estado = this.estado.entregarAMascota();
    }
}