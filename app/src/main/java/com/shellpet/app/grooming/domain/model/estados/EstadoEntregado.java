package com.shellpet.app.grooming.domain.model.estados;

import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;

public class EstadoEntregado implements EstadoServicioGrooming {
    @Override public String obtenerNombre() { return "ENTREGADO"; }

    @Override public EstadoServicioGrooming iniciarAtencion() {
        throw new IllegalStateException("La ficha ya fue cerrada y la mascota entregada.");
    }

    @Override public EstadoServicioGrooming finalizarAtencion() {
        throw new IllegalStateException("La ficha ya fue cerrada y la mascota entregada.");
    }

    @Override public EstadoServicioGrooming entregarAMascota() {
        throw new IllegalStateException("La mascota ya fue entregada previamente a su tutor.");
    }

    @Override public boolean esFinal() { return true; }
}