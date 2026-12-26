package com.shellpet.app.grooming.domain.model.estados;

import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;

public class EstadoEnProceso implements EstadoServicioGrooming {
    @Override public String obtenerNombre() { return "EN_PROCESO"; }

    @Override
    public EstadoServicioGrooming iniciarAtencion() {
        throw new IllegalStateException("El servicio de peluquería ya se encuentra en proceso.");
    }

    @Override
    public EstadoServicioGrooming finalizarAtencion() {
        return new EstadoListo();
    }

    @Override
    public EstadoServicioGrooming entregarAMascota() {
        throw new IllegalStateException("Debe finalizar la sesión de grooming antes de entregar a la mascota.");
    }

    @Override public boolean esFinal() { return false; }
}
