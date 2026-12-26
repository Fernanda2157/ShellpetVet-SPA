package com.shellpet.app.preventive_medicine.domain.model;

public record DosisAplicada(String lote, Long productoId, Long loteId) {
    public DosisAplicada {
        if (lote == null || lote.isBlank()) {
            lote = "LOTE-STD";
        }
        lote = lote.trim().toUpperCase();
    }
}