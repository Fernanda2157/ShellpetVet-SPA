// application/dto/FichaGroomingRespuestaDTO.java
package com.shellpet.app.grooming.application.dto;

import java.time.LocalDateTime;
import java.util.List;

public record FichaGroomingRespuestaDTO(
    Long id,
    Long mascotaId,
    LocalDateTime fechaIngreso,
    List<String> servicios,
    String estadoPiel,
    String estadoPelo,
    boolean tieneParasitos,
    String temperamento,
    String observaciones,
    String indicacionesCliente,
    String accesoriosIngreso,
    String groomerAsignado,
    Double precio,
    String estado
) {}