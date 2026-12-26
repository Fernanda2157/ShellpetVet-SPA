package com.shellpet.app.preventive_medicine.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record AplicarDesparasitacionDTO(
    @NotNull(message = "El ID de la mascota es obligatorio.")
    Long mascotaId,

    @NotBlank(message = "El tipo de desparasitación es obligatorio (INTERNA / EXTERNA).")
    String tipo,

    @NotBlank(message = "El nombre del producto es obligatorio.")
    String producto,

    Double pesoAnimal,
    Long productoId,
    Long loteId,
    String numeroLote,
    LocalDate fechaProximaDosis,
    String veterinarioFirmante,
    String observaciones
) {}