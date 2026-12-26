// infrastructure/persistence/FichaGroomingJpaEntity.java
package com.shellpet.app.grooming.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "fichas_grooming")
@Data
public class FichaGroomingJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mascota_id", nullable = false)
    private Long mascotaId;

    @Column(name = "fecha_ingreso")
    private LocalDateTime fechaIngreso;

    @Column(nullable = false)
    private String servicios;

    @Column(name = "estado_piel")
    private String estadoPiel;

    @Column(name = "estado_pelo")
    private String estadoPelo;

    @Column(name = "tiene_parasitos")
    private Boolean tieneParasitos;

    private String temperamento;

    private String observaciones;

    @Column(name = "indicaciones_cliente")
    private String indicacionesCliente;

    @Column(name = "accesorios_ingreso")
    private String accesoriosIngreso;

    @Column(name = "groomer_asignado")
    private String groomerAsignado;

    @Column(nullable = false)
    private Double precio;

    @Column(name = "estado_servicio", nullable = false)
    private String estadoServicio;
}