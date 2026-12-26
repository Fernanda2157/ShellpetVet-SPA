// infrastructure/persistence/EstadoGroomingFactory.java
package com.shellpet.app.grooming.infrastructure.persistence;

import com.shellpet.app.grooming.domain.model.EstadoServicioGrooming;
import com.shellpet.app.grooming.domain.model.estados.*;

public class EstadoGroomingFactory {

    public static EstadoServicioGrooming crearDesdeTexto(String textoEstado) {
        if (textoEstado == null || textoEstado.isBlank()) {
            return new EstadoEnEspera();
        }

        return switch (textoEstado.toUpperCase()) {
            case "EN_PROCESO" -> new EstadoEnProceso();
            case "LISTO" -> new EstadoListo();
            case "ENTREGADO" -> new EstadoEntregado();
            default -> new EstadoEnEspera();
        };
    }
}