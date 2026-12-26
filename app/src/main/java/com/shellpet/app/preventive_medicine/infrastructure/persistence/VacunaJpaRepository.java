package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VacunaJpaRepository extends JpaRepository<VacunaJpaEntity, Long> {
    List<VacunaJpaEntity> findByMascotaIdOrderByFechaAplicacionDesc(Long mascotaId);
}