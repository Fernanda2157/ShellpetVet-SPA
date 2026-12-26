package com.shellpet.app.grooming.application.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record RegistrarFichaGroomingDTO(
    @NotNull(message = "El ID de la mascota es obligatorio.")
    Long mascotaId,
    
    LocalDateTime fechaIngreso,

    @NotNull(message = "Debe enviar la lista de servicios.")
    List<String> servicios,
    
    String estadoPiel,
    String estadoPelo,
    Boolean tieneParasitos,
    String temperamento,
    String observaciones,
    String indicacionesCliente,
    String accesoriosIngreso,
    String groomerAsignado, // <-- Agregado aquí
    
    @PositiveOrZero(message = "El precio debe ser un valor válido.")
    Double precio
) {}