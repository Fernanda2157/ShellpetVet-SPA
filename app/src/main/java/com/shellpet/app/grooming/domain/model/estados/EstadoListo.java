package com.shellpet.app.grooming.domain.model.estados;

import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;

public class EstadoListo implements EstadoServicioGrooming {
    @Override public String obtenerNombre() { return "LISTO"; }

    @Override public EstadoServicioGrooming iniciarAtencion() {
        throw new IllegalStateException("El servicio ya culminó.");
    }

    @Override public EstadoServicioGrooming finalizarAtencion() {
        throw new IllegalStateException("El servicio ya fue marcado como listo.");
    }

    @Override
    public EstadoServicioGrooming entregarAMascota() {
        return new EstadoEntregado();
    }

    @Override public boolean esFinal() { return false; }
}