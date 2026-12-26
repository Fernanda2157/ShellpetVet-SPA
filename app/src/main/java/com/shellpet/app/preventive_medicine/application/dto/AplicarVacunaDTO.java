package com.shellpet.app.preventive_medicine.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record AplicarVacunaDTO(
    @NotNull(message = "El ID de la mascota es obligatorio.")
    Long mascotaId,

    @NotBlank(message = "El nombre de la vacuna es obligatorio.")
    String nombreVacuna,

    Long productoId,
    Long loteId,
    String numeroLote,
    LocalDate fechaProximoRefuerzo,
    String veterinarioFirmante,
    String observaciones
) {}