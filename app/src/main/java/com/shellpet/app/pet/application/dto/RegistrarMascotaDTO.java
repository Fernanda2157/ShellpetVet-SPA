// application/dto/RegistrarMascotaDTO.java
package com.shellpet.app.pet.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record RegistrarMascotaDTO(
    @NotNull(message = "El ID del cliente tutor es obligatorio.")
    Long clienteId,

    @NotBlank(message = "El nombre de la mascota es obligatorio.")
    String nombre,

    String especie,
    String raza,
    LocalDate fechaNacimiento,
    String sexo,
    boolean esterilizado,
    String tipoManto,
    String observacionesMedicas
) {}