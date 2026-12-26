package com.shellpet.app.grooming.domain.model;

public record ChecklistSalud( 
    String estadoPiel,
    String estadoPelo,
    boolean tieneParasitos,
    Temperamento temperamento,
    String observaciones
) {
    public ChecklistSalud {
        if (estadoPiel == null || estadoPiel.isBlank()) estadoPiel = "SANA";
        if (estadoPelo == null || estadoPelo.isBlank()) estadoPelo = "BUEN_ESTADO";
        if (temperamento == null) temperamento = Temperamento.de("TRANQUILO");
    }
}