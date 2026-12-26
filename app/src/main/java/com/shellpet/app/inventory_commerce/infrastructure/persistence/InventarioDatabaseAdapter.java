package com.shellpet.app.inventory_commerce.infrastructure.persistence;

import com.shellpet.app.inventory_commerce.domain.model.MovimientoInventario;
import com.shellpet.app.inventory_commerce.domain.model.Producto;
import com.shellpet.app.inventory_commerce.domain.repository.ProductoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class InventarioDatabaseAdapter implements ProductoRepository {

    private final ProductoJpaRepository productoJpaRepository;
    private final MovimientoJpaRepository movimientoJpaRepository;

    public InventarioDatabaseAdapter(ProductoJpaRepository productoJpaRepository, MovimientoJpaRepository movimientoJpaRepository) {
        this.productoJpaRepository = productoJpaRepository;
        this.movimientoJpaRepository = movimientoJpaRepository;
    }

    @Override
    public Producto guardar(Producto producto) {
        ProductoJpaEntity entity = ProductoMapper.toEntity(producto);
        ProductoJpaEntity guardado = productoJpaRepository.save(entity);
        return ProductoMapper.toDomain(guardado);
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return productoJpaRepository.findById(id).map(ProductoMapper::toDomain);
    }

    @Override
    public List<Producto> obtenerTodos() {
        return productoJpaRepository.findAll()
                .stream()
                .map(ProductoMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void registrarMovimiento(MovimientoInventario movimiento) {
        MovimientoJpaEntity entity = new MovimientoJpaEntity();
        entity.setProductoId(movimiento.productoId());
        entity.setLoteId(movimiento.loteId());
        entity.setTipoMovimiento(movimiento.tipoMovimiento().valor());
        entity.setCantidad(movimiento.cantidad());
        entity.setPrecioUnitario(movimiento.precioUnitario());
        entity.setFecha(movimiento.fecha());

        movimientoJpaRepository.save(entity);
    }
}