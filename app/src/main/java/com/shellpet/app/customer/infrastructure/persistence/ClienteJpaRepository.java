package com.shellpet.app.customer.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteJpaRepository extends JpaRepository<ClienteJpaEntity, Long> {
    Optional<ClienteJpaEntity> findByTelefono(String telefono);

    @Query("SELECT c FROM ClienteJpaEntity c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :termino, '%')) OR LOWER(c.apellido) LIKE LOWER(CONCAT('%', :termino, '%'))")
    List<ClienteJpaEntity> buscarPorNombreOApellido(@Param("termino") String termino);
}