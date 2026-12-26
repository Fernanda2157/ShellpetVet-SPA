package com.shellpet.app.pet.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MascotaJpaRepository extends JpaRepository<MascotaJpaEntity, Long> {
    List<MascotaJpaEntity> findByClienteId(Long clienteId);
}