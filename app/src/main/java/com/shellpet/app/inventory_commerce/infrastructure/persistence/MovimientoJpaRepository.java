// infrastructure/persistence/MovimientoJpaRepository.java
package com.shellpet.app.inventory_commerce.infrastructure.persistence;

import com.shellpet.app.inventory_commerce.application.dto.ReporteVentasDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovimientoJpaRepository extends JpaRepository<MovimientoJpaEntity, Long> {

    @Query("""
        SELECT new com.shellpet.app.inventory_commerce.application.dto.ReporteVentasDTO(
            p.id, p.nombre, SUM(m.cantidad), SUM(m.cantidad * m.precioUnitario)
        )
        FROM MovimientoJpaEntity m
        JOIN ProductoJpaEntity p ON p.id = m.productoId
        WHERE m.tipoMovimiento = 'SALIDA_VENTA'
        GROUP BY p.id, p.nombre
        ORDER BY SUM(m.cantidad) DESC
    """)
    List<ReporteVentasDTO> obtenerProductosMasVendidos();
}