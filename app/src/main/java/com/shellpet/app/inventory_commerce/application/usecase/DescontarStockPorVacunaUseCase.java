package com.shellpet.app.inventory_commerce.application.usecase;

import com.shellpet.app.inventory_commerce.domain.model.MovimientoInventario;
import com.shellpet.app.inventory_commerce.domain.model.Producto;
import com.shellpet.app.inventory_commerce.domain.model.TipoMovimiento;
import com.shellpet.app.inventory_commerce.domain.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class DescontarStockPorVacunaUseCase {

    private final ProductoRepository productoRepository;

    public DescontarStockPorVacunaUseCase(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional
    public void ejecutar(Long productoId, Long loteId, int cantidad) {
        Producto producto = productoRepository.buscarPorId(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado ID: " + productoId));

        producto.descontarDosisVacuna(loteId, cantidad);
        productoRepository.guardar(producto);

        // Registrar auditoría del movimiento
        MovimientoInventario movimiento = new MovimientoInventario(
            null,
            productoId,
            loteId,
            TipoMovimiento.de("USO_CLINICO_VACUNA"),
            cantidad,
            producto.getPrecioVenta(),
            LocalDateTime.now()
        );

        productoRepository.registrarMovimiento(movimiento);
    }
}