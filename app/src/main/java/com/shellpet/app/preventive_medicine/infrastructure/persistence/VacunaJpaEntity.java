package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_vacunas")
@Data
public class VacunaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mascota_id", nullable = false)
    private Long mascotaId;

    @Column(name = "producto_id")
    private Long productoId;

    @Column(name = "lote_id")
    private Long loteId;

    @Column(name = "numero_lote", length = 50)
    private String numeroLote;

    @Column(name = "nombre_vacuna", nullable = false, length = 100)
    private String nombreVacuna;

    @Column(name = "fecha_aplicacion")
    private LocalDateTime fechaAplicacion;

    @Column(name = "fecha_proximo_refuerzo")
    private LocalDate fechaProximoRefuerzo;

    @Column(name = "veterinario_firmante", length = 100)
    private String veterinarioFirmante;

    @Column(columnDefinition = "TEXT")
    private String observaciones;
}