package com.shellpet.app.preventive_medicine.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CarnetItemRespuestaDTO(
    Long id,
    Long mascotaId,
    String tipoProcedimiento, // "VACUNA", "DESPARASITACION_INTERNA", "DESPARASITACION_EXTERNA", "VITAMINIZACION"
    String nombreProducto,
    Double pesoAnimal,
    String numeroLote,
    LocalDateTime fechaAplicacion,
    LocalDate fechaProximoRefuerzo,
    String veterinarioFirmante,
    String observaciones
) {}