package com.shellpet.app.grooming.domain.model;


public interface EstadoServicioGrooming {
    String obtenerNombre();
    
    EstadoServicioGrooming iniciarAtencion();
    EstadoServicioGrooming finalizarAtencion();
    EstadoServicioGrooming entregarAMascota();
    
    boolean esFinal();
}