package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VitaminizacionJpaRepository extends JpaRepository<VitaminizacionJpaEntity, Long> {
    List<VitaminizacionJpaEntity> findByMascotaIdOrderByFechaAplicacionDesc(Long mascotaId);
}