package com.shellpet.app.inventory_commerce.application.service;

import com.shellpet.app.inventory_commerce.application.dto.ReporteVentasDTO;
import com.shellpet.app.inventory_commerce.infrastructure.persistence.MovimientoJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnalisisVentasService {

    private final MovimientoJpaRepository movimientoJpaRepository;

    public AnalisisVentasService(MovimientoJpaRepository movimientoJpaRepository) {
        this.movimientoJpaRepository = movimientoJpaRepository;
    }

    @Transactional(readOnly = true)
    public List<ReporteVentasDTO> obtenerProductosMasVendidos() {
        return movimientoJpaRepository.obtenerProductosMasVendidos();
    }
}
