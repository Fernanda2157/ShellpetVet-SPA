package com.shellpet.app.preventive_medicine.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DesparasitacionRespuestaDTO(
    Long id,
    Long mascotaId,
    String tipo,
    String producto,
    Double pesoAnimal,
    String numeroLote,
    LocalDateTime fechaAplicacion,
    LocalDate fechaProximaDosis,
    String veterinarioFirmante,
    String observaciones
) {}