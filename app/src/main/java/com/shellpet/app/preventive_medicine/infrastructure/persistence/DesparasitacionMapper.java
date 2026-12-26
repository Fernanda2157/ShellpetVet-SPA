package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.Desparasitacion;
import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;

public class DesparasitacionMapper {
    public static DesparasitacionJpaEntity toEntity(Desparasitacion domain) {
        DesparasitacionJpaEntity entity = new DesparasitacionJpaEntity();
        entity.setId(domain.getId());
        entity.setMascotaId(domain.getMascotaId());
        entity.setTipo(domain.getTipo());
        entity.setProducto(domain.getProducto());
        entity.setPesoAnimal(domain.getPesoAnimal());
        entity.setNumeroLote(domain.getDosis().lote());
        entity.setProductoId(domain.getDosis().productoId());
        entity.setLoteId(domain.getDosis().loteId());
        entity.setFechaAplicacion(domain.getFechaAplicacion());
        entity.setFechaProximaDosis(domain.getFechaProximaDosis());
        entity.setVeterinarioFirmante(domain.getVeterinarioFirmante());
        entity.setObservaciones(domain.getObservaciones());
        return entity;
    }

    public static Desparasitacion toDomain(DesparasitacionJpaEntity entity) {
        DosisAplicada dosis = new DosisAplicada(entity.getNumeroLote(), entity.getProductoId(), entity.getLoteId());
        return new Desparasitacion(
            entity.getId(),
            entity.getMascotaId(),
            entity.getTipo(),
            entity.getProducto(),
            entity.getPesoAnimal(),
            dosis,
            entity.getFechaAplicacion(),
            entity.getFechaProximaDosis(),
            entity.getVeterinarioFirmante(),
            entity.getObservaciones()
        );
    }
}