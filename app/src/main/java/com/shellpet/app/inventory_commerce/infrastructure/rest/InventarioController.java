package com.shellpet.app.inventory_commerce.infrastructure.rest;

import com.shellpet.app.inventory_commerce.application.dto.ProductoRespuestaDTO;
import com.shellpet.app.inventory_commerce.application.dto.RegistrarProductoDTO;
import com.shellpet.app.inventory_commerce.domain.model.Lote;
import com.shellpet.app.inventory_commerce.domain.model.Producto;
import com.shellpet.app.inventory_commerce.domain.repository.ProductoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class InventarioController {

    private final ProductoRepository productoRepository;

    public InventarioController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoRespuestaDTO>> listarProductos() {
        List<ProductoRespuestaDTO> respuesta = productoRepository.obtenerTodos()
                .stream()
                .map(p -> new ProductoRespuestaDTO(
                    p.getId(),
                    p.getCategoriaId(),
                    p.getCodigoBarras(),
                    p.getNombre(),
                    p.getDescripcion(),
                    p.isEsInsumoMedico(),
                    p.getStockMinimo(),
                    p.getStockTotal(),
                    p.getPrecioCompra(),
                    p.getPrecioVenta(),
                    p.requiereReabastecimiento()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/productos")
    public ResponseEntity<ProductoRespuestaDTO> registrarProducto(@Valid @RequestBody RegistrarProductoDTO dto) {
        List<Lote> lotesIniciales = null;
        
        // Si es insumo médico y mandaron los datos del lote, lo instanciamos correctamente
        if (dto.esInsumoMedico() && dto.numeroLote() != null && !dto.numeroLote().trim().isEmpty()) {
            int cantidad = dto.cantidadInicial() != null ? dto.cantidadInicial() : 0;
            
          Lote lote = new Lote(
                null,
                dto.numeroLote(),
                dto.fechaCaducidad(), // 1º la fecha de caducidad (LocalDate)
                cantidad,             // 2º la cantidad inicial (int)
                cantidad              // 3º la cantidad actual o stock (int)
            );
            lotesIniciales = List.of(lote);
        }

        Producto nuevoProducto = new Producto(
            null,
            dto.categoriaId(),
            dto.codigoBarras(),
            dto.nombre(),
            dto.descripcion(),
            dto.esInsumoMedico(),
            dto.stockMinimo(),
            dto.precioCompra(),
            dto.precioVenta(),
            lotesIniciales
        );

        Producto guardado = productoRepository.guardar(nuevoProducto);

        ProductoRespuestaDTO respuesta = new ProductoRespuestaDTO(
            guardado.getId(),
            guardado.getCategoriaId(),
            guardado.getCodigoBarras(),
            guardado.getNombre(),
            guardado.getDescripcion(),
            guardado.isEsInsumoMedico(),
            guardado.getStockMinimo(),
            guardado.getStockTotal(),
            guardado.getPrecioCompra(),
            guardado.getPrecioVenta(),
            guardado.requiereReabastecimiento()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }
}