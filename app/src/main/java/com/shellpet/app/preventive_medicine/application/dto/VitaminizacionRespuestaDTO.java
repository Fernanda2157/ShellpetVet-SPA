package com.shellpet.app.preventive_medicine.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record VitaminizacionRespuestaDTO(
    Long id,
    Long mascotaId,
    String producto,
    Double pesoAnimal,
    String numeroLote,
    LocalDateTime fechaAplicacion,
    LocalDate fechaProximaDosis,
    String veterinarioFirmante,
    String observaciones
) {}