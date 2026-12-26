package com.shellpet.app.inventory_commerce.infrastructure.persistence;

import com.shellpet.app.inventory_commerce.domain.model.Lote;
import com.shellpet.app.inventory_commerce.domain.model.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductoMapper {

    public static ProductoJpaEntity toEntity(Producto domain) {
        ProductoJpaEntity entity = new ProductoJpaEntity();
        entity.setId(domain.getId());
        entity.setCategoriaId(domain.getCategoriaId());
        entity.setCodigoBarras(domain.getCodigoBarras());
        entity.setNombre(domain.getNombre());
        entity.setDescripcion(domain.getDescripcion());
        entity.setEsInsumoMedico(domain.isEsInsumoMedico());
        entity.setStockMinimo(domain.getStockMinimo());
        entity.setPrecioCompra(domain.getPrecioCompra());
        entity.setPrecioVenta(domain.getPrecioVenta());

        if (domain.getLotes() != null) {
            List<LoteJpaEntity> loteEntities = domain.getLotes().stream().map(l -> {
                LoteJpaEntity le = new LoteJpaEntity();
                le.setId(l.getId());
                le.setProductoId(domain.getId());
                le.setNumeroLote(l.getNumeroLote());
                le.setFechaCaducidad(l.getFechaCaducidad());
                le.setCantidadInicial(l.getCantidadInicial());
                le.setCantidadActual(l.getCantidadActual());
                return le;
            }).collect(Collectors.toList());
            entity.setLotes(loteEntities);
        }

        return entity;
    }

    public static Producto toDomain(ProductoJpaEntity entity) {
        List<Lote> lotes = new ArrayList<>();
        if (entity.getLotes() != null) {
            lotes = entity.getLotes().stream()
                    .map(le -> new Lote(le.getId(), le.getNumeroLote(), le.getFechaCaducidad(), le.getCantidadInicial(), le.getCantidadActual()))
                    .collect(Collectors.toList());
        }

        return new Producto(
            entity.getId(),
            entity.getCategoriaId(),
            entity.getCodigoBarras(),
            entity.getNombre(),
            entity.getDescripcion(),
            entity.getEsInsumoMedico() != null && entity.getEsInsumoMedico(),
            entity.getStockMinimo() != null ? entity.getStockMinimo() : 5,
            entity.getPrecioCompra(),
            entity.getPrecioVenta(),
            lotes
        );
    }
}