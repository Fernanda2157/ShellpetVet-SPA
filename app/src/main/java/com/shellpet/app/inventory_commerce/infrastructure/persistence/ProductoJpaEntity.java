package com.shellpet.app.inventory_commerce.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "productos")
@Data
public class ProductoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "categoria_id")
    private Long categoriaId;

    @Column(name = "codigo_barras", unique = true)
    private String codigoBarras;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "es_insumo_medico")
    private Boolean esInsumoMedico;

    @Column(name = "stock_minimo")
    private Integer stockMinimo;

    @Column(name = "precio_compra", nullable = false)
    private Double precioCompra;

    @Column(name = "precio_venta", nullable = false)
    private Double precioVenta;

    @OneToMany(mappedBy = "productoId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<LoteJpaEntity> lotes;
}