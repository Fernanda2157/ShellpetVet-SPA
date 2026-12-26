// infrastructure/persistence/FichaGroomingJpaRepository.java
package com.shellpet.app.grooming.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FichaGroomingJpaRepository extends JpaRepository<FichaGroomingJpaEntity, Long> {
    List<FichaGroomingJpaEntity> findByMascotaId(Long mascotaId);
}