package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;
import com.shellpet.app.preventive_medicine.domain.model.RegistroVacuna;
import com.shellpet.app.preventive_medicine.domain.model.TipoVacuna;

public class VacunaMapper {

    public static VacunaJpaEntity toEntity(RegistroVacuna domain) {
        VacunaJpaEntity entity = new VacunaJpaEntity();
        entity.setId(domain.getId());
        entity.setMascotaId(domain.getMascotaId());
        entity.setNombreVacuna(domain.getVacuna().nombre());
        entity.setNumeroLote(domain.getDosis().lote());
        entity.setProductoId(domain.getDosis().productoId());
        entity.setLoteId(domain.getDosis().loteId());
        entity.setFechaAplicacion(domain.getFechaAplicacion());
        entity.setFechaProximoRefuerzo(domain.getFechaProximoRefuerzo());
        entity.setVeterinarioFirmante(domain.getVeterinarioFirmante());
        entity.setObservaciones(domain.getObservaciones());
        return entity;
    }

    public static RegistroVacuna toDomain(VacunaJpaEntity entity) {
        DosisAplicada dosis = new DosisAplicada(entity.getNumeroLote(), entity.getProductoId(), entity.getLoteId());
        return new RegistroVacuna(
            entity.getId(),
            entity.getMascotaId(),
            TipoVacuna.de(entity.getNombreVacuna()),
            dosis,
            entity.getFechaAplicacion(),
            entity.getFechaProximoRefuerzo(),
            entity.getVeterinarioFirmante(),
            entity.getObservaciones()
        );
    }
}
