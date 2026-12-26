package com.shellpet.app.grooming.domain.model.estados;

import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;

public class EstadoEnEspera implements EstadoServicioGrooming {
    @Override public String obtenerNombre() { return "EN_ESPERA"; }

    @Override
    public EstadoServicioGrooming iniciarAtencion() {
        return new EstadoEnProceso();
    }

    @Override
    public EstadoServicioGrooming finalizarAtencion() {
        throw new IllegalStateException("No se puede finalizar un servicio que no ha iniciado.");
    }

    @Override
    public EstadoServicioGrooming entregarAMascota() {
        throw new IllegalStateException("No se puede entregar la mascota sin atenderla.");
    }

    @Override public boolean esFinal() { return false; }
}