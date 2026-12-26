package com.shellpet.app.preventive_medicine.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record VacunaRespuestaDTO(
    Long id,
    Long mascotaId,
    String vacuna,
    String numeroLote,
    Long productoId,
    Long loteId,
    LocalDateTime fechaAplicacion,
    LocalDate fechaProximoRefuerzo,
    String veterinarioFirmante,
    String observaciones
) {}
