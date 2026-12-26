package com.shellpet.app.inventory_commerce.domain.repository;
import com.shellpet.app.inventory_commerce.domain.model.MovimientoInventario;
import com.shellpet.app.inventory_commerce.domain.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    Producto guardar(Producto producto);
    Optional<Producto> buscarPorId(Long id);
    List<Producto> obtenerTodos();
    void registrarMovimiento(MovimientoInventario movimiento);
}
