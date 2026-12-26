package com.shellpet.app.pet.application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record MascotaRespuestaDTO(
    Long id,
    Long clienteId,
    String nombre,
    String especie,
    String raza,
    LocalDate fechaNacimiento,
    String sexo,
    boolean esterilizado,
    String tipoManto,
    String observacionesMedicas,
    LocalDateTime creadoEn
) {}
