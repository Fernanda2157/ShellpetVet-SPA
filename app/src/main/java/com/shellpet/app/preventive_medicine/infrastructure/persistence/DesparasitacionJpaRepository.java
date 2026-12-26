package com.shellpet.app.preventive_medicine.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DesparasitacionJpaRepository extends JpaRepository<DesparasitacionJpaEntity, Long> {
    List<DesparasitacionJpaEntity> findByMascotaIdOrderByFechaAplicacionDesc(Long mascotaId);
}