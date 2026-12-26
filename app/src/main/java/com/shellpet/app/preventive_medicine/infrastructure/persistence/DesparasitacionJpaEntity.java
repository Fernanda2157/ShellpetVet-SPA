package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_desparasitaciones")
@Data
public class DesparasitacionJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mascota_id", nullable = false)
    private Long mascotaId;

    @Column(nullable = false, length = 20)
    private String tipo; // INTERNA / EXTERNA

    @Column(nullable = false, length = 100)
    private String producto;

    @Column(name = "peso_animal")
    private Double pesoAnimal;

    @Column(name = "producto_id")
    private Long productoId;

    @Column(name = "lote_id")
    private Long loteId;

    @Column(name = "numero_lote", length = 50)
    private String numeroLote;

    @Column(name = "fecha_aplicacion")
    private LocalDateTime fechaAplicacion;

    @Column(name = "fecha_proxima_dosis")
    private LocalDate fechaProximaDosis;

    @Column(name = "veterinario_firmante", length = 100)
    private String veterinarioFirmante;

    @Column(columnDefinition = "TEXT")
    private String observaciones;
}