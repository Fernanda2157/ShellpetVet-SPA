package com.shellpet.app.preventive_medicine.domain.event;

import java.time.LocalDateTime;

public record VacunaAplicadaEvent(
    Long vacunaId,
    Long mascotaId,
    Long productoId,
    Long loteId,
    String numeroLote,
    LocalDateTime fechaAplicacion
) {}