package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import com.shellpet.app.preventive_medicine.domain.model.DosisAplicada;
import com.shellpet.app.preventive_medicine.domain.model.Vitaminizacion;

public class VitaminizacionMapper {
    public static VitaminizacionJpaEntity toEntity(Vitaminizacion domain) {
        VitaminizacionJpaEntity entity = new VitaminizacionJpaEntity();
        entity.setId(domain.getId());
        entity.setMascotaId(domain.getMascotaId());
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

    public static Vitaminizacion toDomain(VitaminizacionJpaEntity entity) {
        DosisAplicada dosis = new DosisAplicada(entity.getNumeroLote(), entity.getProductoId(), entity.getLoteId());
        return new Vitaminizacion(
            entity.getId(),
            entity.getMascotaId(),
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